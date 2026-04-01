import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Random;
import javax.swing.*;

public class HypeEditer100 {

    // 🔊 SOUND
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
                clip.start();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    // ⚽ AUTO CODE
    public static String getAutoCode() {
        return "public class Goal {\n" +
               "    public static void main(String[] args) {\n" +
               "        System.out.println(\"⚽ GOAL!\");\n" +
               "    }\n" +
               "}";
    }

    // ⚽ GOAL POPUP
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

    // ❌ ERROR POPUP
    public static void triggerFailBanner(JFrame frame) {
        JWindow fail = new JWindow();
        fail.setSize(800, 200);

        JLabel label = new JLabel("❌ FAAAAAAAAA!!! ❌", SwingConstants.CENTER);
        label.setFont(new Font("Impact", Font.BOLD, 60));
        label.setOpaque(true);
        label.setBackground(Color.RED);
        label.setForeground(Color.WHITE);

        fail.add(label);

        new Thread(() -> {
            int startX = frame.getX() - 800;
            int y = frame.getY() + 200;

            // Slide IN
            for (int x = startX; x < frame.getX() + 300; x += 25) {
                fail.setLocation(x, y);
                fail.setVisible(true);
                try { Thread.sleep(20); } catch(Exception e){}
            }

            try { Thread.sleep(800); } catch(Exception e){}

            // Slide OUT
            for (int x = fail.getX(); x < frame.getX() + frame.getWidth() + 800; x += 25) {
                fail.setLocation(x, y);
                try { Thread.sleep(20); } catch(Exception e){}
            }

            fail.dispose();
        }).start();
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("🏆 FIFA IDE 🏆");
        frame.setSize(1100, 850);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ⚽ BACKGROUND
        JPanel background = new JPanel() {
            Image bg = new ImageIcon("football_ground.jpg").getImage();
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (bg != null) {
                    g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        background.setLayout(new BorderLayout());
        frame.setContentPane(background);

        // SCOREBOARD
        JLabel scoreboard = new JLabel("MATCH READY", SwingConstants.CENTER);
        scoreboard.setFont(new Font("Impact", Font.BOLD, 42));
        scoreboard.setOpaque(true);
        scoreboard.setBackground(Color.BLACK);
        scoreboard.setForeground(Color.CYAN);
        frame.add(scoreboard, BorderLayout.NORTH);

        // CODE AREA
        JTextArea textArea = new JTextArea(getAutoCode());
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 22));
        textArea.setForeground(Color.WHITE);
        textArea.setOpaque(false);
        textArea.setCaretColor(Color.WHITE);

        JScrollPane scroll = new JScrollPane(textArea);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);

        // TERMINAL
        JTextArea errorArea = new JTextArea();
        errorArea.setFont(new Font("Monospaced", Font.PLAIN, 18));
        errorArea.setForeground(Color.GREEN);
        errorArea.setBackground(Color.BLACK);

        JScrollPane errorScroll = new JScrollPane(errorArea);

        // BUTTON
        JButton runButton = new JButton("⚽ KICK IT ⚽");

        JPanel south = new JPanel(new BorderLayout());
        south.setOpaque(false);

        JPanel topBar = new JPanel(null);
        topBar.setOpaque(false);
        topBar.setPreferredSize(new Dimension(0,60));

        runButton.setBounds(20,10,200,40);
        topBar.add(runButton);

        south.add(topBar, BorderLayout.NORTH);
        south.add(errorScroll, BorderLayout.CENTER);

        // SPLIT
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, scroll, south);
        split.setDividerLocation(550);
        split.setOpaque(false);
        split.setBorder(null);

        frame.add(split, BorderLayout.CENTER);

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

        // RUN BUTTON ACTION
        runButton.addActionListener(e -> {
            new Thread(() -> {
                try {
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

                        triggerFailBanner(frame);  // ❌ ERROR POPUP
                        playSound("boo.wav");
                    }

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }).start();
        });

        frame.setVisible(true);
    }
}