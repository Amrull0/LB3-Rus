public class RabbitAndTurtle {
    public static void main(String[] args) throws InterruptedException {
        AnimalThread rabbit = new AnimalThread("Кролик", Thread.NORM_PRIORITY + 2);
        AnimalThread turtle = new AnimalThread("Черепаха", Thread.NORM_PRIORITY - 2);

        rabbit.start();
        turtle.start();

        // контроль гонки
        while (rabbit.isAlive() && turtle.isAlive()) {
            Thread.sleep(500);

            // если кролик сильно отстал повысим его приоритет
            if (rabbit.getDistance() + 10 < turtle.getDistance()) {
                rabbit.setPriority(Thread.MAX_PRIORITY);
                turtle.setPriority(Thread.MIN_PRIORITY);
            }
            // если черепаха сильно отстала наоборот
            else if (turtle.getDistance() + 10 < rabbit.getDistance()) {
                turtle.setPriority(Thread.MAX_PRIORITY);
                rabbit.setPriority(Thread.MIN_PRIORITY);
            }
        }

        rabbit.stopRunning();
        turtle.stopRunning();

        rabbit.join();
        turtle.join();

        System.out.println("\n=== Результаты гонки ===");
        System.out.println("Кролик: " + rabbit.getDistance() + " м");
        System.out.println("Черепаха: " + turtle.getDistance() + " м");

        if (rabbit.getDistance() > turtle.getDistance()) {
            System.out.println("Победил Кролик!");
        } else if (turtle.getDistance() > rabbit.getDistance()) {
            System.out.println("Победила Черепаха!");
        } else {
            System.out.println("Ничья!");
        }
    }
}
