package fluid;

import java.nio.charset.StandardCharsets;

/** Windows: tytuł okna Spotify to "Wykonawca - Utwór", gdy coś gra. */
public class Spotify {
    public static volatile String song = "Spotify: pauza";

    static void start() {
        Thread t = new Thread(() -> {
            while (true) {
                try {
                    if (Fluid.on[10]) {
                        Process p = new ProcessBuilder("powershell", "-NoProfile", "-Command",
                            "[Console]::OutputEncoding=[Text.Encoding]::UTF8; (Get-Process Spotify -ErrorAction SilentlyContinue | Where-Object MainWindowTitle).MainWindowTitle").start();
                        String s = new String(p.getInputStream().readAllBytes(), StandardCharsets.UTF_8).trim();
                        song = s.contains(" - ") ? "♪ " + s : "Spotify: pauza";
                    }
                    Thread.sleep(3000);
                } catch (Exception e) { return; }
            }
        });
        t.setDaemon(true);
        t.start();
    }
}
