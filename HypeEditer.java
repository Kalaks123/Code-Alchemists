import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Random;
import javax.sound.sampled.*;

public class HypeEditer5 {

    public static void playSound(String fileName) {
        new Thread(() -> {
            try {
                File file = new File(fileName);
                if (!file.exists()) return;
                AudioInputStream ais = AudioSystem.getAudioInputStream(file);
                Clip clip = AudioSystem.getClip();
                clip.open(ais);
                clip.start();
            } catch (Exception e) {}
        }).start();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("🏆 FIFA-IDE: STUPID HACK EDITION 🏆");
        frame.setSize(1100, 850);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(new Color(15, 30, 15));

        // --- 🟨 MINIMIZED YELLOW CARD (SMALLER SIZE) ---
        JWindow yellowCardWindow = new JWindow();
        yellowCardWindow.setSize(300, 150); // Smaller, "Mini" size
        yellowCardWindow.setLocationRelativeTo(frame);
        yellowCardWindow.setBackground(new Color(0,0,0,0));
        JLabel cardLabel = new JLabel("RISK!!!", SwingConstants.CENTER);
        cardLabel.setOpaque(true);
        cardLabel.setBackground(new Color(255, 230, 0)); 
        cardLabel.setFont(new Font("Impact", Font.BOLD, 60)); // Aggressive but fits
        cardLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 8));
        yellowCardWindow.add(cardLabel);

        // 🔝 SCOREBOARD
        JLabel scoreboard = new JLabel("MATCH READY: KICK OFF!", SwingConstants.CENTER);
        scoreboard.setFont(new Font("Impact", Font.ITALIC, 42));
        scoreboard.setOpaque(true);
        scoreboard.setBackground(Color.BLACK);
        scoreboard.setForeground(Color.CYAN);
        frame.add(scoreboard, BorderLayout.NORTH);

        // 📝 EDITOR
        JTextArea textArea = new JTextArea("public class Goal {\n    public static void main(String[] args) {\n        System.out.println(\"GOAL!\");\n    }\n}");
        textArea.setFont(new Font("Consolas", Font.BOLD, 22));
        textArea.setBackground(Color.BLACK);
        textArea.setForeground(new Color(0, 255, 127));
        textArea.setCaretColor(Color.WHITE);
        JScrollPane scroll = new JScrollPane(textArea);

        // ❌ OUTPUT TERMINAL
        JTextArea errorArea = new JTextArea();
        errorArea.setFont(new Font("Monospaced", Font.BOLD, 16));
        errorArea.setBackground(new Color(10, 10, 10));
        errorArea.setForeground(Color.RED);
        errorArea.setEditable(false);
        JScrollPane errorScroll = new JScrollPane(errorArea);
        errorScroll.setPreferredSize(new Dimension(0, 150));

        // 🔘 JUMPING BUTTON WRAPPER
        JPanel southPanel = new JPanel(new BorderLayout());
        JPanel buttonPitch = new JPanel(null); 
        buttonPitch.setPreferredSize(new Dimension(1100, 100));
        buttonPitch.setBackground(new Color(15, 30, 15));

        JButton runButton = new JButton("⚽ KICK IT! ⚽");
        runButton.setFont(new Font("Impact", Font.PLAIN, 28));
        runButton.setBackground(Color.YELLOW);
        runButton.setBounds(450, 20, 200, 60);
        buttonPitch.add(runButton);

        southPanel.add(buttonPitch, BorderLayout.NORTH);
        southPanel.add(errorScroll, BorderLayout.CENTER);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(scroll, BorderLayout.CENTER);
        centerPanel.add(southPanel, BorderLayout.SOUTH);
        frame.add(centerPanel, BorderLayout.CENTER);

        // 🎯 BUTTON JUMP
        runButton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                Random rand = new Random();
                runButton.setLocation(rand.nextInt(frame.getWidth() - 250), rand.nextInt(40));
                playSound("whistle.wav"); 
            }
        });

        // ⏱️ THE 15-SECOND REFEREE TIMER
        Timer refereeTimer = new Timer(15000, e -> {
            playSound("whistle.wav"); 
            yellowCardWindow.setVisible(true);
            scoreboard.setText("⚠️ WARNING: RISK!!!");
            scoreboard.setBackground(Color.YELLOW);
            scoreboard.setForeground(Color.BLACK);
        });

        textArea.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                if (yellowCardWindow.isVisible()) {
                    yellowCardWindow.setVisible(false);
                    scoreboard.setText("MATCH RESUMED...");
                    scoreboard.setBackground(Color.BLACK);
                    scoreboard.setForeground(Color.CYAN);
                }
                refereeTimer.restart();
            }
        });

        // ▶ RUN LOGIC
        runButton.addActionListener(e -> {
            new Thread(() -> {
                try {
                    refereeTimer.stop();
                    errorArea.setText("--- PROCESSING ---");
                    
                    int varTime = new Random().nextInt(3000) + 1000;
                    scoreboard.setText("📺 VAR REVIEWING...");
                    Thread.sleep(varTime);

                    PrintWriter pw = new PrintWriter("Goal.java");
                    pw.println(textArea.getText());
                    pw.close();

                    Process compile = Runtime.getRuntime().exec("javac Goal.java");
                    int result = compile.waitFor();

                    if (result == 0) {
                        scoreboard.setText("✅ GOALLLLLLL!!!!");
                        scoreboard.setBackground(new Color(0,140,0));
                        playSound("cheer.wav");
                        
                        Process run = Runtime.getRuntime().exec("java Goal");
                        java.util.Scanner s = new java.util.Scanner(run.getInputStream());
                        errorArea.setForeground(Color.GREEN);
                        errorArea.setText("MATCH OUTPUT:\n");
                        while(s.hasNextLine()) errorArea.append("> " + s.nextLine() + "\n");
                        s.close();
                    } else {
                        scoreboard.setText("🚫 RED CARD!");
                        scoreboard.setBackground(new Color(180,0,0));
                        playSound("boo.wav");
                        
                        java.util.Scanner sErr = new java.util.Scanner(compile.getErrorStream());
                        errorArea.setForeground(Color.RED);
                        errorArea.setText("REFEREE ERRORS:\n");
                        while(sErr.hasNextLine()) errorArea.append(sErr.nextLine() + "\n");
                        sErr.close();
                    }
                    
                    Thread.sleep(3000);
                    SwingUtilities.invokeLater(() -> {
                        scoreboard.setText("MATCH READY: KICK OFF!");
                        scoreboard.setBackground(Color.BLACK);
                        scoreboard.setForeground(Color.CYAN);
                        refereeTimer.start();
                    });

                } catch (Exception ex) {}
            }).start();
        });

        frame.setVisible(true);
        refereeTimer.start();
    }
}