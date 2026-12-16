package stopwatch;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.Timer;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StopWatch {
    private static int elapsedSeconds = 0;
    private static int recordCount = 0;
    private static Timer timer;
    private static JLabel timeLabel;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Stopwatch");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // 1. Ust Kisim: Gecen Sure (JLabel)
        timeLabel = new JLabel("00:00", JLabel.CENTER);
        timeLabel.setFont(new Font("Arial", Font.BOLD, 42));
        mainPanel.add(timeLabel, BorderLayout.NORTH);

        // 2. Orta Kisim: Butonlar (Start, Stop, Record, Restart)
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 8, 8));
        JButton startButton = new JButton("Start");
        JButton stopButton = new JButton("Stop");
        JButton recordButton = new JButton("Record");
        JButton restartButton = new JButton("Restart");

        buttonPanel.add(startButton);
        buttonPanel.add(stopButton);
        buttonPanel.add(recordButton);
        buttonPanel.add(restartButton);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        // 3. Alt Kisim: Kaydedilen Sureler (JTextArea)
        JTextArea recordArea = new JTextArea(6, 20);
        recordArea.setEditable(false);
        recordArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(recordArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Recorded times"));
        mainPanel.add(scrollPane, BorderLayout.SOUTH);

        // Saniyede bir (1000 ms) calisan Swing Timer
        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                elapsedSeconds++;
                updateTimeDisplay();
            }
        });

        // START: Kaldigi yerden devam eder; zaten calisiyorsa hizi bozulmaz
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!timer.isRunning()) {
                    timer.start();
                }
            }
        });

        // STOP: Sayaci duraklatir ve mevcut sureyi ekranda tutar
        stopButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                timer.stop();
            }
        });

        // RECORD: Mevcut sureyi alt satira ekler, kronometrenin calisma durumunu bozmaz
        recordButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                recordCount++;
                recordArea.append(recordCount + "  " + timeLabel.getText() + "\n");
            }
        });

        // RESTART: Ekrani 00:00 yapar, kayitlari temizler ve hemen saymaya baslar
        restartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                elapsedSeconds = 0;
                recordCount = 0;
                updateTimeDisplay();
                recordArea.setText("");
                timer.restart();
            }
        });

        frame.add(mainPanel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static void updateTimeDisplay() {
        int minutes = elapsedSeconds / 60;
        int seconds = elapsedSeconds % 60;
        timeLabel.setText(String.format("%02d:%02d", minutes, seconds));
    }
}