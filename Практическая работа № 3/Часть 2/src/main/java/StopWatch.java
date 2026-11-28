// Секундомер измеряет разность двух показаний монотонного таймера System.nanoTime.
public final class StopWatch {
    private long startTime;
    private long endTime;

    public StopWatch() {
        start();
    }

    public void start() {
        startTime = System.nanoTime();
        endTime = startTime;
    }

    public void stop() {
        endTime = System.nanoTime();
    }

    public long getStartTime() {
        return startTime;
    }

    public long getEndTime() {
        return endTime;
    }

    public long getElapsedTime() {
        return (endTime - startTime) / 1_000_000;
    }
}
