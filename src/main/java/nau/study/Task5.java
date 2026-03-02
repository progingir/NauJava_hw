package nau.study;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URI;

public class Task5 implements Task {
    private final String urlStr;
    private final String fileDest;
    private volatile boolean isRunning = false;
    private Thread downloadThread;

    public Task5(String urlStr, String fileDest) {
        this.urlStr = urlStr;
        this.fileDest = fileDest;
    }

    @Override
    public void start() {
        if (isRunning) return;
        isRunning = true;

        downloadThread = new Thread(() -> {
            File file = new File(fileDest);
            try (BufferedInputStream in = new BufferedInputStream(URI.create(urlStr).toURL().openStream());
                 FileOutputStream out = new FileOutputStream(file)) {

                byte[] dataBuffer = new byte[1024];
                int bytesRead;

                while (isRunning && (bytesRead = in.read(dataBuffer, 0, 1024)) != -1) {
                    out.write(dataBuffer, 0, bytesRead);
                }

            } catch (IOException e) {
                System.out.println(e.getMessage());
            }

            if (!isRunning && file.exists()) {
                file.delete();
            }
        });

        downloadThread.start();
    }

    @Override
    public void stop() {
        isRunning = false;
        if (downloadThread != null) {
            downloadThread.interrupt();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Task5 task = new Task5("https://httpbin.org/bytes/500000", "downloaded_file.bin");

        task.start();
        Thread.sleep(50);
        task.stop();
    }
}