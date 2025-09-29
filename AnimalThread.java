public class AnimalThread extends Thread {
    private String animalName;
    private int distance = 0;   //дистанция
    private volatile boolean running = true;

    public AnimalThread(String name, int priority) {
        this.animalName = name;
        this.setName(name);
        this.setPriority(priority);
    }
    public int getDistance() {
        return distance;
    }
    public void stopRunning() {
        running = false;
    }

    @Override
    public void run() {
        while (running && distance < 100) {
            try {
                // случайный шаг (1–5 метров)
                distance += (int) (Math.random() * 5 + 1);
                System.out.println(animalName + " пробежал " + distance + " м (приоритет " + getPriority() + ")");
                Thread.sleep(200); //имитация времени бега
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println(animalName + " завершил гонку!");
    }
}
