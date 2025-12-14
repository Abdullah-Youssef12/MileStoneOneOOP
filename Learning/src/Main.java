import static java.lang.Math.random;

public static void main()
{

// int  choice;
// int x;
// int y;
// Scanner sc=new Scanner(System.in);
// System.out.println("Enter your choice");
//
// choice=sc.nextInt();
// switch (choice) {
//     case (1):
//         System.out.println("Enter the first number");
//         x=sc.nextInt();
//         System.out.println("Enter the second number");
//         y=sc.nextInt();
//         System.out.printf("The sum of the two numbers is %d ", x+y);
//         break;
//     case (2):
//         System.out.println("Enter the first number");
//         x=sc.nextInt();
//         System.out.println("Enter the second number");
//         y=sc.nextInt();
//         System.out.printf("The difference of the two numbers is %d ", x-y);
//         break;
//     case (3):
//         System.out.println("Enter the first number");
//         x=sc.nextInt();
//         System.out.println("Enter the second number");
//         y=sc.nextInt();
//         System.out.printf("The product of the two numbers is %d", x*y);
//         break;

//    int grade;
//    int student=1;
//    int sum=0;
//    Scanner input = new Scanner(System.in);
//    while(student<=6)
//    {
//        System.out.printf("Enter the grade of student %d : ",student);
//        grade = input.nextInt();
//        sum+=grade;
//        student++;
//
//    }
//    System.out.printf("The average is %d",sum/6);

    int value=0;
    int sum=0;
    Scanner sc=new Scanner(System.in);
//    while(true)
//    {
//        System.out.println("Enter number");
//        value=sc.nextInt();
//        sum+=value;
//        if(value<=0)
//        {
//            break;
//        }
//
//
//    }
//
//    System.out.println("The sum is "+sum);

    int guess=0;
    int rnd= (int)(Math.random()*100);
    Scanner sc1=new Scanner(System.in);
    int trials;
    while(true)
    {
        System.out.println("Enter your guess: ");
        guess=sc1.nextInt();
        if(guess==rnd)
        {
            break;
        }
        else
            {
            System.out.println("Retry ya ahbal ");
            }

    }

    System.out.println("YOU GOT IT RIGHT!");







}























    
