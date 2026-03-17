public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Используйте флаг run=problem или run=solution");
            return;
        }

        boolean avoidDeadlock = args[0].equals("run=solution");
        int count = 5;
        Philosopher[] philosophers = new Philosopher[count];
        Fork[] forks = new Fork[count];

        for (int i = 0; i < count; i++) {
            forks[i] = new Fork(i);
        }

        for (int i = 0; i < count; i++) {
            Fork leftFork = forks[i];
            Fork rightFork = forks[(i + 1) % count];

            philosophers[i] = new Philosopher(i, leftFork, rightFork, avoidDeadlock);
            philosophers[i].start();
        }
    }
}