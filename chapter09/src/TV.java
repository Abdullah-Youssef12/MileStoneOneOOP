public class TV
{
    int channel=1;
    int volumeLevel=1;
    boolean on=false;

    public TV()
    {

    }

    public void turnON()
    {
        on=true;
    }

    public void turnOFF()
    {
        on=false;

    }
    public  void setVolume(int volume)
    {
        if(on && this.volumeLevel >=1 && this.volumeLevel<=7)
        {
            this.volumeLevel=volume;

        }
    }
    public void setChannel(int channel)
    {
        if(on && this.channel >=1 && this.volumeLevel<=120)
        {
            this.channel=channel;
        }

    }

    public void channelup()
    {
        if(on && channel<120)
        {
            channel++;
        }
    }
    public void channeldown()
    {
        if(on && channel>1)
        {
            channel--;
        }
    }
    public void volumeUp()
    {
        if(on && volumeLevel<7)
        {
            volumeLevel++;
        }
    }
    public void volumeDown()
    {
        if(on && volumeLevel>1)
        {
            volumeLevel--;
        }
    }



}
