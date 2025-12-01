class Printer {
    private int number = 1;     // shared counter
    private int max;            // max limit

    public Printer(int max) {
        this.max = max;
    }

    public synchronized void printOdd() {
        while (number <= max) {
            while (number % 2 == 0) {     // not odd -> wait
                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            // print odd number
            System.out.println("Odd  : " + number);
            number++;

            notify();   // allow even thread to run
        }
    }

    public synchronized void printEven() {
        while (number <= max) {
            while (number % 2 != 0) {     // not even -> wait
                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            // print even number
            System.out.println("Even : " + number);
            number++;

            notify();   // allow odd thread to run
        }
    }
}

public class OddEvenThreads {
    public static void main(String[] args) {

        Printer printer = new Printer(10);   // print till 10

        Thread oddThread = new Thread(new Runnable() {
            @Override
            public void run() {
                printer.printOdd();
            }
        });

        Thread evenThread = new Thread(new Runnable() {
            @Override
            public void run() {
                printer.printEven();
            }
        });

        oddThread.start();
        evenThread.start();
    }
}
