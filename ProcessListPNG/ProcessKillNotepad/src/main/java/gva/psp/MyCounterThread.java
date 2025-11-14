package gva.psp;

public class MyCounterThread extends Thread
{
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {

                System.out.println("Counting " + i);

        }

    }
}
