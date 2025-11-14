package gva.psp;

public class CountThread extends Thread {
    private int num;
    boolean finish = false;

    public CountThread(String name) {
        this.setName(name);
        this.num = 1;
    }

    public int getNum() {
        return num;
    }

    public String getRunnerName() {
        return this.getName();
    }

    public void setFinish(boolean finish)
    {
        this.finish = finish;
    }

    @Override
    public void run() {

        while (!finish && num < 1000) {
            try {
                sleep((int) (Math.random() * 20));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            this.num++;
        }


    }
}
