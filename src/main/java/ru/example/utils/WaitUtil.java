package ru.example.utils;

public class WaitUtil {
    /**
     * Выполняет метод с ожиданием перед действием
     */
    public static void executeWithPreWait(final RunnableWithException action, final long sleepTime) {
        try {
            Thread.sleep(sleepTime);
            action.run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Exception: " + e.getMessage());
        }
    }

    /**
     * Выполняет метод с ожиданием после действия
     */
    public static void executeWithPostWait(final RunnableWithException action, final long sleepTime) {
        try {
            action.run();
            Thread.sleep(sleepTime);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Exception: " + e.getMessage());
        }
    }

    /**
     * Выполняет метод с ожиданием перед и после действия
     */
    public static void executeWithSurroundWait(final RunnableWithException action, final long sleepTime) {
        try {
            Thread.sleep(sleepTime);
            action.run();
            Thread.sleep(sleepTime);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Exception: " + e.getMessage());
        }
    }

    @FunctionalInterface
    public interface RunnableWithException {
        void run() throws InterruptedException;
    }
}

