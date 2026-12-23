package ballmove;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class BallMove {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Move a Ball to the Clicked Point");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        BallPanel panel = new BallPanel();
        frame.add(panel);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    static class BallPanel extends JPanel {
        private int ballX;
        private int ballY;
        private int targetX;
        private int targetY;
        private boolean initialized = false;
        private final int radius = 20;
        private final int step = 4;
        private Timer timer;

        public BallPanel() {
            setPreferredSize(new Dimension(600, 400));
            setBackground(Color.WHITE);

            // Tiklanan noktayi hedef olarak kaydet
            addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    targetX = e.getX();
                    targetY = e.getY();
                    if (!timer.isRunning()) {
                        timer.start();
                    }
                }
            });

            // Her tikte topu hedefe dogru kucuk adimlarla hareket ettir
            timer = new Timer(16, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    int dx = targetX - ballX;
                    int dy = targetY - ballY;

                    // X ekseni hareketi
                    if (Math.abs(dx) <= step) {
                        ballX = targetX;
                    } else {
                        ballX += (dx > 0) ? step : -step;
                    }

                    // Y ekseni hareketi
                    if (Math.abs(dy) <= step) {
                        ballY = targetY;
                    } else {
                        ballY += (dy > 0) ? step : -step;
                    }

                    repaint();

                    // Hedefe ulasildiysa dur
                    if (ballX == targetX && ballY == targetY) {
                        timer.stop();
                    }
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            // Ilk acilista topu panelin tam ortasina yerlestir
            if (!initialized) {
                ballX = getWidth() / 2;
                ballY = getHeight() / 2;
                targetX = ballX;
                targetY = ballY;
                initialized = true;
            }

            // Topun merkezini (ballX, ballY) olacak sekilde ciz
            g.setColor(Color.DARK_GRAY);
            g.fillOval(ballX - radius, ballY - radius, radius * 2, radius * 2);
        }
    }
}
