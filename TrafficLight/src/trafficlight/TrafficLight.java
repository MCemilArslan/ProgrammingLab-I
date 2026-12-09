package trafficlight;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class TrafficLightPanel extends JPanel {
    private static final int RED = 0;
    private static final int YELLOW = 1;
    private static final int GREEN = 2;
    private JLabel statusLabel = new JLabel("Red 10 s", JLabel.CENTER);

    private int currentLight = RED;
    private int secondsElapsed = 0;
    private final Timer timer;

    public TrafficLightPanel() {
        setPreferredSize(new Dimension(200, 380));
        setLayout(new BorderLayout());
        add(statusLabel, BorderLayout.SOUTH);

        timer = new Timer(200, (ActionEvent e) -> {
            secondsElapsed++;
            
            if (currentLight == RED && secondsElapsed >= 10) {
                currentLight = YELLOW;
                secondsElapsed = 0;
                repaint();
            } else if (currentLight == YELLOW && secondsElapsed >= 3) {
                currentLight = GREEN;
                secondsElapsed = 0;
                repaint();
            } else if (currentLight == GREEN && secondsElapsed >= 7) {
                currentLight = RED;
                secondsElapsed = 0;
                repaint();
            }
            
            if (currentLight == RED) {
                statusLabel.setText("Red " + (10 - secondsElapsed) + " s");
            } else if (currentLight == YELLOW) {
                statusLabel.setText("Yellow " + (3 - secondsElapsed) + " s");
            } else if (currentLight == GREEN) {
                statusLabel.setText("Green " + (7 - secondsElapsed) + " s");
            }
        });

        timer.start();
    }

    public void restartCycle() {
        currentLight = RED;
        secondsElapsed = 0;
        statusLabel.setText("Red 10 s");
        timer.restart();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Dis kutu (Housing)
        g.setColor(Color.DARK_GRAY);
        g.fillRect(50, 30, 100, 310);

        // 1. Kirmizi Lamba (Ust)
        g.setColor(currentLight == RED ? Color.RED : Color.RED.darker().darker());
        g.fillOval(65, 45, 70, 70);

        // 2. Sari Lamba (Orta)
        g.setColor(currentLight == YELLOW ? Color.YELLOW : Color.YELLOW.darker().darker());
        g.fillOval(65, 145, 70, 70);

        // 3. Yesil Lamba (Alt)
        g.setColor(currentLight == GREEN ? Color.GREEN : Color.GREEN.darker().darker());
        g.fillOval(65, 245, 70, 70);
    }
}

public class TrafficLight {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Traffic Light Controller");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        TrafficLightPanel lightPanel = new TrafficLightPanel();
        frame.add(lightPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton restartButton = new JButton("Restart");

        restartButton.addActionListener((ActionEvent e) -> {
            lightPanel.restartCycle();
        });

        buttonPanel.add(restartButton);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
