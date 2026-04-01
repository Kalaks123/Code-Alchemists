import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Random;

public class HypeEditer3 {

    public static void playSound(String fileName) {
        new Thread(() -> {
            try {
                File file = new File(fileName);
                if (!file.exists()) return;
                javax.sound.sampled.AudioInputStream ais = javax.sound.sampled.AudioSystem.getAudioInputStream(file);
                javax.sound.sampled.Clip clip = javax.sound.sampled.AudioSystem.getClip();
                clip.open(ais);
                clip.start();
            } catch (Exception e) {}
        }).start();
    }

    public static void triggerGoalStriker(JFrame frame) {
        JWindow strikerWin = new JWindow();
        strikerWin.setSize(400, 400);
        strikerWin.setLocationRelativeTo(frame);
        strikerWin.setBackground(new Color(0,0,0,0));
        JLabel striker = new JLabel("🏃‍♂️⚽🔥", SwingConstants.CENTER);
        striker.setFont(new Font("Serif", Font.PLAIN, 150));
        strikerWin.add(striker);

        new Thread(() -> {
            strikerWin.setVisible(true);
            try { Thread.sleep(800); } catch (Exception e) {}
            strikerWin.dispose();
        }).start();
    }

    public static void triggerPitchInvasion(JFrame frame) {
        JWindow streaker = new JWindow();
        streaker.setSize(120, 120);
        streaker.setBackground(new Color(0, 0, 0, 0));
        JLabel man = new JLabel("🏃‍♂️");
        man.setFont(new Font("Serif", Font.PLAIN, 80));
        streaker.add(man);

        new Thread(() -> {
            int baseY = frame.getY() + 400;
            for (int x = frame.getX() - 150; x < frame.getX() + frame.getWidth() + 100; x += 20) {
                int bounce = (int)(Math.sin(x * 0.1) * 30);
                streaker.setLocation(x, baseY + bounce);
                streaker.setVisible(true);
                try { Thread.sleep(30); } catch (Exception e) {}
            }
            streaker.dispose();
        }).start();
    }

    public static void triggerFahhOverlay(JFrame frame) {
        JWindow fahhWindow = new JWindow();
        fahhWindow.setSize(950, 450);
        fahhWindow.setLocationRelativeTo(frame);
        fahhWindow.setBackground(new Color(0, 0, 0, 0));
        JLabel label = new JLabel("FAHH!!", SwingConstants.CENTER);
        label.setOpaque(true);
        label.setBackground(new Color(180, 0, 0, 230));
        label.setFont(new Font("Impact", Font.BOLD, 230));
        label.setForeground(Color.BLACK);
        label.setBorder(BorderFactory.createLineBorder(Color.WHITE, 15));
        fahhWindow.add(label);

        new Thread(() -> {
            fahhWindow.setVisible(true);
            try { Thread.sleep(1100); } catch (Exception e) {}
            fahhWindow.dispose();
        }).start();
    }

    public static void triggerGoalBlast(JFrame frame) {
        new Thread(() -> {
            Random r = new Random();
            Point org = frame.getLocation();
            for (int i = 0; i < 35; i++) {
                frame.setLocation(org.x + r.nextInt(41)-20, org.y + r.nextInt(41)-20);
                frame.getContentPane().setBackground(new Color(r.nextInt(256), r.nextInt(256), r.nextInt(256)));
                try { Thread.sleep(40); } catch (Exception e) {}
            }
            frame.setLocation(org);
            frame.getContentPane().setBackground(new Color(15, 30, 15));
        }).start();
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("🏆 FIFA-IDE: STUPID HACK EDITION 🏆");
        frame.setSize(1100, 850);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(new Color(15, 30, 15));

        // 🔝 SCOREBOARD
        JLabel scoreboard = new JLabel("MATCH READY: KICK OFF!", SwingConstants.CENTER);
        scoreboard.setFont(new Font("Impact", Font.ITALIC, 42));
        scoreboard.setOpaque(true);
        scoreboard.setBackground(Color.BLACK);
        scoreboard.setForeground(Color.CYAN);
        frame.add(scoreboard, BorderLayout.NORTH);

        // 📝 EDITOR
        JTextArea textArea = new JTextArea(
            "public class Goal {\n" +
            "    public static void main(String[] args) {\n" +
            "        System.out.println(\"GOAL!\");\n" +
            "    }\n" +
            "}"
        );
        textArea.setFont(new Font("Consolas", Font.BOLD, 22));
        textArea.setBackground(Color.BLACK);
        textArea.setForeground(new Color(0, 255, 127));
        textArea.setCaretColor(Color.WHITE);

        JScrollPane scroll = new JScrollPane(textArea);

        // ❌ OUTPUT TERMINAL
        JTextArea errorArea = new JTextArea();
        errorArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        errorArea.setBackground(Color.BLACK);
        errorArea.setForeground(Color.RED);
        errorArea.setEditable(false);

        JScrollPane errorScroll = new JScrollPane(errorArea);
        errorScroll.setPreferredSize(new Dimension(0, 120));

        // 🔘 BUTTON
        JButton runButton = new JButton("⚽ KICK IT! ⚽");
        runButton.setFont(new Font("Impact", Font.PLAIN, 28));
        runButton.setBackground(Color.YELLOW);

        // ⭐ SOUTH PANEL (FIXED STRUCTURE)
        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.setBackground(new Color(15, 30, 15));

        JPanel buttonWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 5));
        buttonWrapper.setBackground(new Color(15, 30, 15));
        buttonWrapper.add(runButton);

        southPanel.add(buttonWrapper, BorderLayout.NORTH);
        southPanel.add(errorScroll, BorderLayout.CENTER);

        // CENTER PANEL
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(scroll, BorderLayout.CENTER);
        centerPanel.add(southPanel, BorderLayout.SOUTH);

        frame.add(centerPanel, BorderLayout.CENTER);

        // 🎯 BUTTON MOVE (SAFE)
        runButton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                int gap = new Random().nextInt(200);

                buttonWrapper.removeAll();
                buttonWrapper.setLayout(new FlowLayout(FlowLayout.LEFT, gap, 5));
                buttonWrapper.add(runButton);

                buttonWrapper.revalidate();
                buttonWrapper.repaint();
            }
        });

        // 🟨 TIMER
        Timer yellowCard = new Timer(5000, e -> {
            scoreboard.setText("⚠️ RISK!");
            scoreboard.setBackground(Color.YELLOW);
            scoreboard.setForeground(Color.BLACK);
        });

        textArea.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                yellowCard.restart();
                scoreboard.setBackground(Color.BLACK);
                scoreboard.setForeground(Color.CYAN);
                textArea.setBackground(Color.BLACK);
                textArea.setForeground(new Color(0, 255, 127));
            }
        });

        // ▶ RUN LOGIC
        runButton.addActionListener(e -> {
            new Thread(() -> {
                try {
                    yellowCard.stop();
                    errorArea.setText("");

                    scoreboard.setText("📺 VAR REVIEWING...");
                    Thread.sleep(2000);

                    PrintWriter pw = new PrintWriter("Goal.java");
                    pw.println(textArea.getText());
                    pw.close();

                    Process process = Runtime.getRuntime().exec("javac Goal.java");

                    BufferedReader err = new BufferedReader(
                            new InputStreamReader(process.getErrorStream())
                    );

                    StringBuilder errors = new StringBuilder();
                    String line;
                    while ((line = err.readLine()) != null) {
                        errors.append(line).append("\n");
                    }

                    process.waitFor();

                    if (errors.length() == 0) {

                        scoreboard.setText("✅ GOAL!");
                        scoreboard.setBackground(new Color(0,140,0));
                        scoreboard.setForeground(Color.WHITE);

                        errorArea.setForeground(Color.GREEN);
                        errorArea.setText("No errors. Clean goal!");

                        triggerGoalStriker(frame);
                        playSound("cheer.wav");
                        triggerGoalBlast(frame);

                    } else {

                        scoreboard.setText("🚫 OUT!");
                        scoreboard.setBackground(new Color(180,0,0));
                        scoreboard.setForeground(Color.WHITE);

                        errorArea.setForeground(Color.RED);
                        errorArea.setText(errors.toString());

                        textArea.setBackground(new Color(200,0,0));
                        textArea.setForeground(Color.WHITE);

                        playSound("boo.wav");
                        triggerFahhOverlay(frame);
                    }

                } catch (Exception ex) {}
            }).start();
        });

        frame.setVisible(true);
        yellowCard.start();
    }
}