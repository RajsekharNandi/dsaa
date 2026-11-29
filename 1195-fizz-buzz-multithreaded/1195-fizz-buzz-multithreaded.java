class FizzBuzz {
    private int n;
    private int currentNumber = 1;
    private int flag = 3;

    public FizzBuzz(int n) {
        this.n = n;
    }

    public synchronized void fizz(Runnable printFizz)
            throws InterruptedException {

        while (currentNumber <= n) {
            while (flag != 0 && currentNumber <= n) {
                wait();
            }

            if (currentNumber <= n) {
                printFizz.run();
                currentNumber++;
                flag = 3;
                notifyAll();
            }
        }
    }

    public synchronized void buzz(Runnable printBuzz)
            throws InterruptedException {

        while (currentNumber <= n) {
            while (flag != 1 && currentNumber <= n) {
                wait();
            }

            if (currentNumber <= n) {
                printBuzz.run();
                currentNumber++;
                flag = 3;
                notifyAll();
            }
        }
    }

    public synchronized void fizzbuzz(Runnable printFizzBuzz)
            throws InterruptedException {

        while (currentNumber <= n) {
            while (flag != 2 && currentNumber <= n) {
                wait();
            }

            if (currentNumber <= n) {
                printFizzBuzz.run();
                currentNumber++;
                flag = 3;
                notifyAll();
            }
        }
    }

    public synchronized void number(IntConsumer printNumber)
            throws InterruptedException {

        while (currentNumber <= n) {

            if (currentNumber % 3 == 0 && currentNumber % 5 == 0) {
                flag = 2;
            }
            else if (currentNumber % 3 == 0) {
                flag = 0;
            }
            else if (currentNumber % 5 == 0) {
                flag = 1;
            }
            else {
                printNumber.accept(currentNumber);
                currentNumber++;
                notifyAll();
                continue;
            }

            notifyAll();
            wait();
        }
    }
}
