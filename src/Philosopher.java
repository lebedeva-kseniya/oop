public class Philosopher  extends Thread {

    private final int id;
    private final Fork leftFork;
    private final Fork rightFork;
    private final boolean avoidDeadlock;

    public Philosopher (int id, Fork rightFork, Fork leftFork, boolean avoidDeadlock) {
        this.id = id;
        this.leftFork = leftFork;
        this.rightFork = rightFork;
        this.avoidDeadlock = avoidDeadlock;
    }

    private void log(String action) {
        System.out.println("Философ " + id + " " + action);
    }

    private void doAction(String action) throws InterruptedException {
        log(action);
        Thread.sleep((long) (Math.random() * 1000));
    }

    @Override
    public void run() {
        try {
            while (true) {
                doAction("размышляет");

                if (avoidDeadlock && id == 4) {
                    synchronized (rightFork) {
                        log("взял правую вилку " + rightFork.getId());
                        synchronized (leftFork) {
                            eat();
                        }
                    }
                } else {
                    synchronized (leftFork) {
                        log("взял левую вилку " + leftFork.getId());
                        synchronized (rightFork) {
                            eat();
                        }
                    }
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void eat() throws InterruptedException {
        log("взял правую вилку " + rightFork.getId() + " и начал есть");
        Thread.sleep((long) (Math.random() * 1000));
        log("положил вилки и закончил есть");
    }
}
