import database.Database;
import entities.issues.*;
import entities.project.Component;
import entities.project.Project;
import entities.sprint.Sprint;
import entities.users.User;
import managers.IssueManager;
import managers.ProjectManager;
import managers.UserManager;
import services.AccessService;
import services.BacklogService;
import services.IssueSearchService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // -------------------------
        // 0) Reset in-memory database (optional but very useful for clean tests)
        // -------------------------
        resetDatabase();

        printHeader("1) USER MANAGEMENT TESTS (REGISTER + LOGIN)");

        AccessService accessService = new AccessService();

        User reporter = new User("U1", "Ali", "ali@mail.com", "1234");
        User dev1     = new User("U2", "Sara", "sara@mail.com", "1234");
        User dev2     = new User("U3", "Omar", "omar@mail.com", "1234");

        // Register users
        System.out.println("Register Ali: " + accessService.register(reporter)); // expected true
        System.out.println("Register Sara: " + accessService.register(dev1));     // expected true
        System.out.println("Register Omar: " + accessService.register(dev2));     // expected true

        // Duplicate register (email conflict)
        User duplicateEmail = new User("U99", "Ali2", "ali@mail.com", "9999");
        System.out.println("Register duplicate email (ali@mail.com): " + accessService.register(duplicateEmail)); // expected false

        // Login tests
        System.out.println("Login Ali correct: " + (accessService.login("ali@mail.com", "1234") != null)); // expected true
        System.out.println("Login Ali wrong password: " + (accessService.login("ali@mail.com", "wrong") != null)); // expected false
        System.out.println("Login unknown email: " + (accessService.login("x@mail.com", "1234") != null)); // expected false


        printHeader("2) PROJECT + COMPONENTS TESTS");

        Project project = new Project("P1", "Agile Tool");
        Component ui = new Component("C1", "UI");
        Component backend = new Component("C2", "Backend");

        // Attach components to project (assumes Project has getComponents())
        project.getComponents().add(ui);
        project.getComponents().add(backend);

        ProjectManager.save(project);

        System.out.println("Project saved: " + project.getName());
        System.out.println("Project components count: " + project.getComponents().size());


        printHeader("3) ISSUE CREATION TESTS (EPIC / STORY / TASK / BUG)");

        // Epic
        Epic epic = new Epic(
                "EPIC-1",
                "User Management Epic",
                "Users epic summary",
                "Epic description...",
                "TO DO",
                null,
                Priority.HIGH,
                reporter
        );
        epic.addLabel("users");
        epic.getComponents().add(backend);
        epic.addComment("Epic created by reporter.");

        // Story
        Story story = new Story(
                "STORY-1",
                "Login Story",
                "Login summary",
                "Login description...",
                "IN PROGRESS",
                dev1,
                Priority.MEDIUM,
                reporter
        );
        story.addLabel("auth");
        story.addLabel("users");
        story.getComponents().add(ui);
        story.addComment("Story is being implemented.");

        // Task
        Task task = new Task(
                "TASK-1",
                "Validate email format",
                "Validate email",
                "Check that email has @ and .",
                "IN PROGRESS",
                dev1,
                Priority.LOW,
                5,           // estimate
                reporter
        );
        task.addLabel("auth");
        task.getComponents().add(backend);
        task.addComment("Task started.");

        // Bug
        Bug bug = new Bug(
                "BUG-1",
                "Login crash",
                "Crash on empty password",
                "Steps: leave password empty -> crash.",
                "TO DO",
                dev2,
                Priority.CRITICAL,
                "Major",     // severity
                reporter
        );
        bug.addLabel("auth");
        bug.addLabel("urgent");
        bug.getComponents().add(backend);
        bug.addComment("Bug reported, needs fix.");

        // Hierarchy: Epic -> Story -> Task
        epic.addStory(story);
        story.addTask(task);

        // Link: BUG-1 BLOCKS TASK-1 (Jira-like link)
        bug.link(IssueLinkType.BLOCKS, task);

        // Save to IssueManager (in-memory)
        IssueManager.save(epic);
        IssueManager.save(story);
        IssueManager.save(task);
        IssueManager.save(bug);

        System.out.println("Issues saved count: " + IssueManager.findAll().size());

        System.out.println("Epic stories count: " + epic.getStories().size());   // expected 1
        System.out.println("Story tasks count: " + story.getTasks().size());    // expected 1
        System.out.println("Bug severity: " + bug.getSeverity());               // expected Major
        System.out.println("Bug links count: " + bug.getLinks().size());        // expected 1
        System.out.println("Bug BLOCKS count: " + bug.getLinkedIssues(IssueLinkType.BLOCKS).size()); // expected 1
        System.out.println("Task comments count: " + task.commentCount());      // expected >= 1


        printHeader("4) TASK PROGRESS TESTS (ESTIMATE / LOG WORK / REMAINING)");

        System.out.println("Task estimate: " + task.getEstimate());          // expected 5
        System.out.println("Task logged: " + task.getLoggedWork());          // expected 0
        System.out.println("Task remaining: " + task.getRemainingWork());    // expected 5

        task.logWork(2);

        System.out.println("After logWork(2) -> logged: " + task.getLoggedWork());       // expected 2
        System.out.println("After logWork(2) -> remaining: " + task.getRemainingWork()); // expected 3


        printHeader("5) SPRINT + BACKLOG TESTS (ADD/REMOVE AND COMPUTE BACKLOG)");

        Sprint sprint1 = new Sprint(
                "S1",
                "Sprint 1",
                LocalDate.now(),
                LocalDate.now().plusDays(14),
                "Finish core auth"
        );

        // Put some issues in sprint
        sprint1.getItems().add(story);
        sprint1.getItems().add(task);

        List<Sprint> allSprints = new ArrayList<>();
        allSprints.add(sprint1);

        BacklogService backlogService = new BacklogService();

        System.out.println("Sprint items count: " + sprint1.getItems().size()); // expected 2

        List<Issue> backlogBefore = backlogService.getBacklog(allSprints);
        System.out.println("Backlog size BEFORE adding bug to sprint: " + backlogBefore.size());
        System.out.println("Backlog contains BUG-1? " + containsIssueId(backlogBefore, "BUG-1")); // expected true

        // Move BUG-1 to sprint using BacklogService (prevents duplicates if you coded it that way)
        System.out.println("Add BUG-1 to sprint via BacklogService: " + backlogService.addIssueToSprint(bug, sprint1)); // expected true
        System.out.println("Sprint items count AFTER adding bug: " + sprint1.getItems().size()); // expected 3

        List<Issue> backlogAfterAdd = backlogService.getBacklog(allSprints);
        System.out.println("Backlog size AFTER adding bug to sprint: " + backlogAfterAdd.size());
        System.out.println("Backlog contains BUG-1? " + containsIssueId(backlogAfterAdd, "BUG-1")); // expected false

        // Remove TASK-1 from sprint -> should go back to backlog (because backlog is computed)
        System.out.println("Remove TASK-1 from sprint via BacklogService: " + backlogService.removeIssueFromSprint("TASK-1", sprint1)); // expected true
        System.out.println("Sprint items count AFTER removing TASK-1: " + sprint1.getItems().size()); // expected 2

        List<Issue> backlogAfterRemove = backlogService.getBacklog(allSprints);
        System.out.println("Backlog contains TASK-1 now? " + containsIssueId(backlogAfterRemove, "TASK-1")); // expected true


        printHeader("6) SEARCH + FILTER TESTS (Jira-like Queries)");

        IssueSearchService searchService = new IssueSearchService();

        printList("byStatus(TO DO)", searchService.byStatus("TO DO"));
        printList("byAssigneeId(U2) [Sara]", searchService.byAssigneeId("U2"));
        printList("byReporterId(U1) [Ali]", searchService.byReporterId("U1"));
        printList("byLabel(auth)", searchService.byLabel("auth"));
        printList("byPriority(CRITICAL)", searchService.byPriority(Priority.CRITICAL));
        printList("byComponentName(Backend)", searchService.byComponentName("Backend"));
        printList("byType(BUG)", searchService.byType(IssueType.BUG));
        printList("textSearch(login)", searchService.textSearch("login"));

        // Combined filter example
        List<Issue> combined = searchService.filter(
                "TO DO",         // status
                null,            // assigneeId
                "U1",            // reporterId
                "urgent",        // label
                Priority.CRITICAL,
                IssueType.BUG,
                "login",         // keyword
                "Backend"        // componentName
        );
        printList("COMBINED FILTER (TODO + reporter U1 + urgent + CRITICAL + BUG + login + Backend)", combined);

        printHeader("✅ ALL TESTS COMPLETED");
    }

    // ---------------------------------------------------
    // Helpers
    // ---------------------------------------------------

    private static void resetDatabase() {
        try {
            if (Database.users != null) Database.users.clear();
            if (Database.issues != null) Database.issues.clear();
            if (Database.projects != null) Database.projects.clear();
            // if you have Database.sprints, clear it too (optional):
            // if (Database.sprints != null) Database.sprints.clear();
        } catch (Exception ignored) {
            // If your Database class structure differs, it won't stop the tests.
        }
    }

    private static void printHeader(String title) {
        System.out.println("\n==================================================");
        System.out.println(title);
        System.out.println("==================================================");
    }

    private static void printList(String label, List<Issue> issues) {
        System.out.println("\n--- " + label + " | count=" + issues.size() + " ---");
        for (Issue i : issues) {
            String assignee = (i.getAssignee() == null) ? "Unassigned" : i.getAssignee().getName();
            String reporter = (i.getReporter() == null) ? "Unknown" : i.getReporter().getName();
            System.out.println(i.getId()
                    + " | " + i.getTitle()
                    + " | status=" + i.getStatus()
                    + " | priority=" + i.getPriority()
                    + " | assignee=" + assignee
                    + " | reporter=" + reporter
                    + " | labels=" + i.getLabels());
        }
    }

    private static boolean containsIssueId(List<Issue> list, String id) {
        for (Issue i : list) {
            if (i.getId().equals(id)) return true;
        }
        return false;
    }
}
