import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Random;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class HypeEditer7 {

    // --- COLORS ---
    private static final Color ACCENT_CYAN = new Color(0, 255, 242);
    private static final Color ACCENT_RED = new Color(255, 45, 85);
    private static final Color TEXT_MAIN = new Color(220, 220, 220);

    // 🔊 SOUND
    public static void playSound(String fileName) {
        new Thread(() -> {
            try {
                File file = new File(fileName);
                if (!file.exists()) return;
                javax.sound.sampled.AudioInputStream audio =
                        javax.sound.sampled.AudioSystem.getAudioInputStream(file);
                javax.sound.sampled.Clip clip = javax.sound.sampled.AudioSystem.getClip();
                clip.open(audio);
                clip.start();
            } catch (Exception e) {}
        }).start();
    }

    // 🖼 BACKGROUND PANEL
    static class BackgroundPanel extends JPanel {
        private Image image;

        public BackgroundPanel(String path) {
            image = new ImageIcon(path).getImage();
            setLayout(new BorderLayout());
        }

        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
        }
    }

    public static String getAutoCode() {
        return "public class Goal {\n" +
               "    public static void main(String[] args) {\n" +
               "        System.out.println(\"⚽ GOAL!\");\n" +
               "    }\n" +
               "}";
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("STADIUM IDE");
        frame.setSize(1100, 850);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ✅ SET BACKGROUND IMAGE
        BackgroundPanel bg = new BackgroundPanel("football.jpg");
        frame.setContentPane(bg);

        // 🏆 TOP BAR
        JLabel scoreboard = new JLabel("STATUS: READY", SwingConstants.CENTER);
        scoreboard.setFont(new Font("Monospaced", Font.BOLD, 32));
        scoreboard.setForeground(ACCENT_CYAN);
        scoreboard.setOpaque(false);
        bg.add(scoreboard, BorderLayout.NORTH);

        // 💻 TEXT AREA
        JTextArea textArea = new JTextArea(getAutoCode());
        textArea.setFont(new Font("Consolas", Font.PLAIN, 18));
        textArea.setForeground(TEXT_MAIN);
        textArea.setCaretColor(ACCENT_CYAN);
        textArea.setOpaque(false);

        JScrollPane scroll = new JScrollPane(textArea);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        bg.add(scroll, BorderLayout.CENTER);

        // ⚽ BOTTOM PANEL
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);

        JPanel pitch = new JPanel(null);
        pitch.setPreferredSize(new Dimension(0, 100));
        pitch.setOpaque(false);

        JButton runButton = new JButton("KICK_IT");
        runButton.setBounds(450, 20, 150, 45);
        runButton.setBackground(ACCENT_CYAN);
        runButton.setForeground(Color.BLACK);
        runButton.setBorder(new LineBorder(Color.BLACK));
        pitch.add(runButton);

        JTextArea output = new JTextArea();
        output.setEditable(false);
        output.setForeground(Color.WHITE);
        output.setOpaque(false);

        JScrollPane outScroll = new JScrollPane(output);
        outScroll.setOpaque(false);
        outScroll.getViewport().setOpaque(false);

        bottom.add(pitch, BorderLayout.NORTH);
        bottom.add(outScroll, BorderLayout.CENTER);

        bg.add(bottom, BorderLayout.SOUTH);

        // 🎮 BUTTON JUMP LOGIC
        final int[] escape = {0};
        runButton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                if (escape[0] < 5) {
                    Random r = new Random();
                    int x = r.nextInt(Math.max(1, pitch.getWidth() - 150));
                    int y = r.nextInt(Math.max(1, pitch.getHeight() - 50));
                    runButton.setLocation(x, y);
                    escape[0]++;
                }
            }
        });

        // ▶ RUN LOGIC
        runButton.addActionListener(e -> {
            escape[0] = 0;
            runButton.setLocation(450, 20);

            new Thread(() -> {
                try {
                    output.setText("> Running...\n");

                    PrintWriter pw = new PrintWriter("Goal.java");
                    pw.println(textArea.getText());
                    pw.close();

                    Process compile = Runtime.getRuntime().exec("javac Goal.java");
                    compile.waitFor();

                    if (compile.exitValue() == 0) {
                        Process run = Runtime.getRuntime().exec("java Goal");
                        BufferedReader br = new BufferedReader(
                                new InputStreamReader(run.getInputStream()));

                        String line;
                        StringBuilder res = new StringBuilder();
                        while ((line = br.readLine()) != null) {
                            res.append(line).append("\n");
                        }

                        scoreboard.setText("GOAL SCORED ⚽");
                        output.setText(res.toString());
                        playSound("cheer.wav");

                    } else {
                        BufferedReader br = new BufferedReader(
                                new InputStreamReader(compile.getErrorStream()));

                        String line;
                        StringBuilder err = new StringBuilder();
                        while ((line = br.readLine()) != null) {
                            err.append(line).append("\n");
                        }

                        scoreboard.setText("ERROR ❌");
                        output.setText(err.toString());
                        playSound("boo.wav");
                    }

                } catch (Exception ex) {
                    output.setText("Error: " + ex.getMessage());
                }
            }).start();
        });

        frame.setVisible(true);
    }
}