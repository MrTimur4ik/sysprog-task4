public class Main {
    static final int COUNT = 1000000;
    static int counter = 0;

    static void increase() {
        for (int i = 0; i < COUNT; i++) {
            // Операция ++ не атомарна: потоки могут потерять приращения.
            counter++;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread first = new Thread(Main::increase);
        Thread second = new Thread(Main::increase);
        first.start();
        second.start();
        first.join();
        second.join();

        System.out.println("Ожидалось: " + (COUNT + COUNT));
        System.out.println("Получено: " + counter);
        System.out.println("Потеряно: " + (COUNT + COUNT - counter));
    }
}
