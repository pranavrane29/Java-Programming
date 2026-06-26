class A extends Thread
{
    public int count = 0;
    public boolean iterate = true;

    public void run()
    {
        while(iterate)
        {
            count++;
        }
    }

    public void stopp()
    {
        iterate = false;
    }
}

class ThreadPriorityDemo
{
    public static void main(String ar[]) throws InterruptedException
    {
        A a1 = new A();
        A a2 = new A();

        a1.setPriority(Thread.NORM_PRIORITY + 2);
        a2.setPriority(Thread.NORM_PRIORITY - 2);

        a1.start();
        a2.start();

        System.out.println("First thread is paused, second thread is working");
        a1.sleep(2000);

        System.out.println("Second thread is paused, first thread is working");
        a2.sleep(2000);

        a1.stopp();
        a2.stopp();

        System.out.println("Value for high priority : " + a1.count);
        System.out.println("Value for low priority : " + a2.count);
    }
} 