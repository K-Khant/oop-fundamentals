public class Counter{
    //data
    private int count;

    //constructer
    public Counter(){
        count = 0;
    }

    public void click(){
        count++;
    }

    public int getCount(){
        return count;
    }

    public void reset(){
        count = 0;
    }
}