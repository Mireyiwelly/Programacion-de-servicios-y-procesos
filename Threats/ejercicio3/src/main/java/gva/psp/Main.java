package gva.psp;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CountThread A = new CountThread("A"
                );
        CountThread B = new CountThread("B");
        CountThread C = new CountThread("C");



        A.start();
        B.start();
        C.start();
        boolean superado = false;
        do {
            try {
                Thread.sleep(100);
            } catch (Exception e) {
                System.out.println(e);
            }
            System.out.print("Thread " + A.getRunnerName() + " " + A.getNum());
            System.out.print("  " + B.getRunnerName() + " " + B.getNum());
            System.out.print("  " + C.getRunnerName() + " " + C.getNum());
            System.out.println();

            if(A.getNum() >= 700) {
                A.setFinish(true);
            }
        } while (A.isAlive() || B.isAlive() || C.isAlive());
        System.out.println("La carrera ha terminado");
}




    }
