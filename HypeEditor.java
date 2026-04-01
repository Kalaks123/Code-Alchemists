import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.sound.sampled.*;
import java.util.Random;
import java.util.Scanner;

public class HypeEditor {
    
    // --- AUDIO ENGINE ---
    public static void playSound(String fileName) {
        new Thread(() -> {
            try {
                File file = new File(fileName);
                if (!file.exists()) return;
                AudioInputStream ais = AudioSystem.getAudioInputStream(file);
                Clip clip = AudioSystem.getClip();
                clip.open(ais);
                clip.start();
                // Keep thread alive for short sounds
                Thread.sleep(clip.getMicrosecondLength() / 1000);
            } catch (Exception e) { }
        }).start();
    }

    // --- RIOT SHAKE EFFECT ---
    public static void shakeWindow(JFrame frame) {
        new Thread(() -> {
            Point loc = frame.getLocation();
            for (int i = 0; i < 20; i++) {
                try {
                    int x = new Random().nextInt(20) - 10;
                    int y = new Random().nextInt(20) - 10;
                    frame.setLocation(loc.x + x, loc.y + y);
                    Thread.sleep(20);
                } catch (Exception e) {}
            }
            frame.setLocation(loc);
        }).start();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("🏆 STUPID HACK: WORLD CUP IDE 🏆");
        frame.setSize(1100, 850);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(15, 15, 15));

        // 1. NEON SCOREBOARD
        JLabel scoreboard = new JLabel("READY FOR KICK-OFF", SwingConstants.CENTER);
        scoreboard.setBounds(0, 0, 1100, 70);
        scoreboard.setFont(new Font("Impact", Font.ITALIC, 35));
        scoreboard.setOpaque(true);
        scoreboard.setBackground(Color.BLACK);
        scoreboard.setForeground(Color.CYAN);
        frame.add(scoreboard);

        // Scoreboard Flash Timer
        new Timer(500, e -> {
            Color[] colors = {Color.CYAN, Color.MAGENTA, Color.YELLOW, Color.WHITE};
            if(scoreboard.getText().contains("GOAL")) 
                scoreboard.setForeground(colors[new Random().nextInt(colors.length)]);
        }).start();

        // 2. THE PITCH (Editor)
        JTextArea textArea = new JTextArea();
        textArea.setFont(new Font("Consolas", Font.BOLD, 22));
        textArea.setBackground(Color.BLACK);
        textArea.setForeground(new Color(50, 255, 50));
        textArea.setCaretColor(Color.WHITE);
        JScrollPane editorScroll = new JScrollPane(textArea);
        editorScroll.setBounds(50, 90, 1000, 440);
        editorScroll.setBorder(BorderFactory.createLineBorder(new Color(34, 139, 34), 6));
        frame.add(editorScroll);

        // 3. THE KICK BUTTON (Jumping Target)
        JButton runButton = new JButton("⚽ KICK IT! ⚽");
        runButton.setBounds(450, 560, 220, 80);
        runButton.setFont(new Font("Impact", Font.PLAIN, 30));
        runButton.setBackground(Color.YELLOW);
        runButton.setFocusPainted(false);
        frame.add(runButton);

        // 4. COMMENTARY (Console)
        JTextArea console = new JTextArea();
        console.setEditable(false);
        console.setBackground(new Color(25, 25, 25));
        console.setForeground(Color.WHITE);
        console.setFont(new Font("Monospaced", Font.BOLD, 15));
        JScrollPane consoleScroll = new JScrollPane(console);
        consoleScroll.setBounds(50, 660, 1000, 120);
        consoleScroll.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.GRAY, 2), " LIVE COMMENTARY ", 0, 0, null, Color.WHITE));
        frame.add(consoleScroll);

        // --- JUMPING BUTTON LOGIC ---
        runButton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                Random r = new Random();
                int nx = r.nextInt(frame.getWidth() - 250);
                int ny = 500 + r.nextInt(150);
                runButton.setLocation(nx, ny);
                runButton.setBackground(new Color(r.nextInt(256), r.nextInt(256), r.nextInt(256)));
                scoreboard.setText("MISS! KEEP RUNNING!");
                scoreboard.setForeground(Color.YELLOW);
            }
        });

        // --- THE "STUPID" RUN ENGINE ---
        runButton.addActionListener(e -> {
            new Thread(() -> {
                try {
                    // Step A: VAR Review Delay
                    scoreboard.setText("📺 VAR REVIEW: CHECKING FOR OFFSIDE...");
                    scoreboard.setForeground(Color.ORANGE);
                    console.setText("--- REFEREE IS AT THE MONITOR... ---\n");
                    Thread.sleep(2500); 

                    // Step B: Save & Compile
                    PrintWriter writer = new PrintWriter("UserCode.java");
                    writer.println(textArea.getText());
                    writer.close();

                    Process compile = Runtime.getRuntime().exec("javac UserCode.java");
                    if (compile.waitFor() == 0) {
                        // GOAL! SUCCESS FLOW
                        scoreboard.setText("GOALLLLLLL!!!! 🏆");
                        textArea.setBackground(new Color(0, 100, 50));
                        
                        // Audio Sequence
                        playSound("horn.wav");
                        Thread.sleep(1000);
                        playSound("cheer.wav");

                        // Camera Flash Sequence
                        for(int i = 0; i < 6; i++) {
                            playSound("camera.wav");
                            frame.getContentPane().setBackground(Color.WHITE);
                            Thread.sleep(70);
                            frame.getContentPane().setBackground(new Color(15, 15, 15));
                            Thread.sleep(130);
                        }

                        // Execution
                        Process p = Runtime.getRuntime().exec("java UserCode");
                        Scanner s = new Scanner(p.getInputStream());
                        while(s.hasNextLine()) console.append("> " + s.nextLine() + "\n");
                        s.close();

                    } else {
                        // RED CARD! FAILURE FLOW
                        scoreboard.setText("RED CARD! 🟥 RIOT IN THE STANDS!");
                        textArea.setBackground(new Color(150, 0, 0));
                        playSound("boo.wav");
                        shakeWindow(frame);

                        Scanner sErr = new Scanner(compile.getErrorStream());
                        while(sErr.hasNextLine()) console.append("❌ REF: " + sErr.nextLine() + "\n");
                        sErr.close();
                    }
                } catch (Exception ex) { }
            }).start();
        });

        frame.setVisible(true);
    }
}