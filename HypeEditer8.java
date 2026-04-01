import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Random;
import javax.swing.*;

public class HypeEditer5 {

    public static void playSound(String fileName) {
        new Thread(() -> {
            try {
                File file = new File(fileName);
                if (!file.exists()) return;

                javax.sound.sampled.AudioInputStream audio =
                        javax.sound.sampled.AudioSystem.getAudioInputStream(file);

                javax.sound.sampled.Clip clip =
                        javax.sound.sampled.AudioSystem.getClip();

                clip.open(audio);
                clip.setFramePosition(0);
                clip.start();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    public static String getAutoCode() {
        return "public class Goal {\n" +
               "    public static void main(String[] args) {\n" +
               "        System.out.println(\"⚽ GOAL!\");\n" +
               "    }\n" +
               "}";
    }

    public static void triggerFahhAndRed(JFrame frame) {
        JWindow win = new JWindow();
        win.setSize(900, 400);
        win.setLocationRelativeTo(frame);

        JPanel panel = new JPanel() {
            double angle = 0;
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;

                g2.setFont(new Font("Impact", Font.BOLD, 180));
                g2.translate(getWidth()/2, getHeight()/2);
                g2.rotate(angle);

                g2.setColor(Color.RED);
                g2.drawString("FAHH!!", -300, 50);

                angle += 0.15;
            }
        };

        panel.setOpaque(false);
        win.add(panel);

        new Thread(() -> {
            win.setVisible(true);

            for (int i = 0; i < 40; i++) {
                panel.repaint();
                try { Thread.sleep(30); } catch(Exception e){}
            }

            win.dispose();
            triggerRedCard(frame);

        }).start();
    }

    public static void triggerRedCard(JFrame frame) {
        JWindow win = new JWindow();
        win.setSize(350, 450);
        win.setLocationRelativeTo(frame);

        JPanel panel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;

                g2.setColor(Color.RED);
                g2.fillRoundRect(80, 50, 180, 280, 30, 30);

                g2.setColor(Color.WHITE);
                g2.setStroke(new BasicStroke(6));
                g2.drawRoundRect(80, 50, 180, 280, 30, 30);
            }
        };

        panel.setOpaque(false);
        win.add(panel);

        new Thread(() -> {
            win.setVisible(true);
            try { Thread.sleep(900); } catch(Exception e){}
            win.dispose();
        }).start();
    }

    public static void triggerYellowCard(JFrame frame) {
        JWindow win = new JWindow();
        win.setSize(350, 450);
        win.setLocationRelativeTo(frame);

        JPanel panel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;

                g2.setColor(Color.YELLOW);
                g2.fillRoundRect(80, 50, 180, 280, 30, 30);

                g2.setColor(Color.BLACK);
                g2.setStroke(new BasicStroke(6));
                g2.drawRoundRect(80, 50, 180, 280, 30, 30);
            }
        };

        panel.setOpaque(false);
        win.add(panel);

        new Thread(() -> {
            win.setVisible(true);
            try { Thread.sleep(700); } catch(Exception e){}
            win.dispose();
        }).start();
    }

    public static void triggerGoalBanner(JFrame frame) {
        JWindow goal = new JWindow();
        goal.setSize(800, 200);

        JLabel label = new JLabel("⚽ GOOOOAAALLL!!! ⚽", SwingConstants.CENTER);
        label.setFont(new Font("Impact", Font.BOLD, 60));
        label.setOpaque(true);
        label.setBackground(new Color(0,140,0));
        label.setForeground(Color.WHITE);

        goal.add(label);

        new Thread(() -> {
            int startX = frame.getX() - 800;
            int y = frame.getY() + 200;

            for (int x = startX; x < frame.getX() + 300; x += 25) {
                goal.setLocation(x, y);
                goal.setVisible(true);
                try { Thread.sleep(20); } catch(Exception e){}
            }

            try { Thread.sleep(800); } catch(Exception e){}

            for (int x = goal.getX(); x < frame.getX() + frame.getWidth() + 800; x += 25) {
                goal.setLocation(x, y);
                try { Thread.sleep(20); } catch(Exception e){}
            }

            goal.dispose();
        }).start();
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("🏆 FIFA IDE 🏆");
        frame.setSize(1100, 850);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // ⚽ PERFECT FULLSCREEN BACKGROUND
        JPanel background = new JPanel() {
            Image bg = new ImageIcon("football_ground.jpg").getImage();

            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                int panelWidth = getWidth();
                int panelHeight = getHeight();

                int imgWidth = bg.getWidth(this);
                int imgHeight = bg.getHeight(this);

                double scale = Math.max(
                    (double) panelWidth / imgWidth,
                    (double) panelHeight / imgHeight
                );

                int newW = (int) (imgWidth * scale);
                int newH = (int) (imgHeight * scale);

                int x = (panelWidth - newW) / 2;
                int y = (panelHeight - newH) / 2;

                g.drawImage(bg, x, y, newW, newH, this);
            }
        };

        background.setLayout(new BorderLayout());
        frame.setContentPane(background);

        JLabel scoreboard = new JLabel("MATCH READY", SwingConstants.CENTER);
        scoreboard.setFont(new Font("Impact", Font.BOLD, 42));
        scoreboard.setOpaque(true);
        scoreboard.setBackground(Color.BLACK);
        scoreboard.setForeground(Color.CYAN);

        frame.add(scoreboard, BorderLayout.NORTH);

        JTextArea textArea = new JTextArea(getAutoCode());
        JScrollPane scroll = new JScrollPane(textArea);

        JTextArea errorArea = new JTextArea();
        JScrollPane errorScroll = new JScrollPane(errorArea);

        JButton runButton = new JButton("⚽ KICK IT ⚽");

        JPanel south = new JPanel(new BorderLayout());
        JPanel topBar = new JPanel(null);

        topBar.setPreferredSize(new Dimension(0,60));
        runButton.setBounds(20, 10, 200, 40);
        topBar.add(runButton);

        south.add(topBar, BorderLayout.NORTH);
        south.add(errorScroll, BorderLayout.CENTER);

        frame.add(scroll, BorderLayout.CENTER);
        frame.add(south, BorderLayout.SOUTH);

        // 🔥 GLASS EFFECT (VISIBLE UI + BACKGROUND)
        textArea.setOpaque(true);
        textArea.setBackground(new Color(0,0,0,160));
        textArea.setForeground(Color.WHITE);

        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);

        south.setOpaque(false);
        topBar.setOpaque(false);

        errorArea.setOpaque(true);
        errorArea.setBackground(new Color(0,0,0,160));
        errorArea.setForeground(Color.WHITE);

        errorScroll.setOpaque(false);
        errorScroll.getViewport().setOpaque(false);

        final int[] escapeCount = {0};

        runButton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                if (escapeCount[0] < 5) {
                    int x = new Random().nextInt(850);
                    int y = new Random().nextInt(50);
                    runButton.setLocation(x, y);
                    escapeCount[0]++;
                }
            }
        });

        textArea.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                if (textArea.getText().trim().isEmpty()) {
                    SwingUtilities.invokeLater(() ->
                        textArea.setText(getAutoCode())
                    );
                }
            }
        });

        Timer yellowTimer = new Timer(5000, e -> {
            scoreboard.setText("🟨 YELLOW CARD!");
            scoreboard.setBackground(Color.YELLOW);
            triggerYellowCard(frame);
        });

        textArea.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                yellowTimer.restart();
                scoreboard.setText("PLAYING...");
                scoreboard.setBackground(Color.BLACK);
            }
        });

        runButton.addActionListener(e -> {
            new Thread(() -> {
                try {
                    yellowTimer.stop();
                    errorArea.setText("");

                    PrintWriter pw = new PrintWriter("Goal.java");
                    pw.println(textArea.getText());
                    pw.close();

                    Process compile = Runtime.getRuntime().exec("javac Goal.java");
                    compile.waitFor();

                    BufferedReader err = new BufferedReader(
                            new InputStreamReader(compile.getErrorStream())
                    );

                    StringBuilder errors = new StringBuilder();
                    String line;

                    while ((line = err.readLine()) != null) {
                        errors.append(line).append("\n");
                    }

                    if (errors.length() == 0) {

                        Process run = Runtime.getRuntime().exec("java Goal");

                        BufferedReader output = new BufferedReader(
                                new InputStreamReader(run.getInputStream())
                        );

                        StringBuilder result = new StringBuilder();
                        while ((line = output.readLine()) != null) {
                            result.append(line).append("\n");
                        }

                        scoreboard.setText("⚽ GOAL!");
                        scoreboard.setBackground(new Color(0,140,0));

                        errorArea.setForeground(Color.GREEN);
                        errorArea.setText(result.toString());

                        triggerGoalBanner(frame);
                        playSound("cheer.wav");

                    } else {

                        scoreboard.setText("🟥 RED CARD!");
                        scoreboard.setBackground(Color.RED);

                        errorArea.setForeground(Color.RED);
                        errorArea.setText(errors.toString());

                        triggerFahhAndRed(frame);
                        playSound("boo.wav");
                    }

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }).start();
        });

        frame.setVisible(true);
        yellowTimer.start();
    }
}