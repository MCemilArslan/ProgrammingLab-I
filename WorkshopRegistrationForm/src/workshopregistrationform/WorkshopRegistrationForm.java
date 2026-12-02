package workshopregistrationform;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class WorkshopRegistrationForm {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Workshop registration");
        JPanel mainPanel = new JPanel(new GridLayout(1, 3, 18, 10));
        mainPanel.setBorder(new EmptyBorder(14, 14, 14, 14));

        // ================= SOL KOLON: NAME & WORKSHOP =================
        JPanel leftCol = new JPanel();
        leftCol.setLayout(new BoxLayout(leftCol, BoxLayout.Y_AXIS));

        JLabel name = new JLabel("Participant name");
        name.setFont(name.getFont().deriveFont(Font.BOLD));
        JTextField writeName = new JTextField(14);
        writeName.setMaximumSize(new Dimension(Integer.MAX_VALUE, writeName.getPreferredSize().height));

        JLabel workshop = new JLabel("Workshop");
        workshop.setFont(workshop.getFont().deriveFont(Font.BOLD));
        String[] products = {"Robotics 150 TL", "Design 100 TL", "Coding 120 TL"};
        JComboBox<String> workshopList = new JComboBox<>(products);
        workshopList.setSelectedIndex(-1);
        workshopList.setMaximumSize(new Dimension(Integer.MAX_VALUE, workshopList.getPreferredSize().height));

        leftCol.add(name);
        leftCol.add(Box.createVerticalStrut(4));
        leftCol.add(writeName);
        leftCol.add(Box.createVerticalStrut(12));
        leftCol.add(workshop);
        leftCol.add(Box.createVerticalStrut(4));
        leftCol.add(workshopList);

        // ================= ORTA KOLON: SESSION, KIT, FEE, BUTTONS =================
        JPanel midCol = new JPanel();
        midCol.setLayout(new BoxLayout(midCol, BoxLayout.Y_AXIS));

        JLabel session = new JLabel("Session");
        session.setFont(session.getFont().deriveFont(Font.BOLD));
        JRadioButton morning = new JRadioButton("Morning");
        JRadioButton afternoon = new JRadioButton("Afternoon");

        ButtonGroup sessionBtn = new ButtonGroup();
        sessionBtn.add(morning);
        sessionBtn.add(afternoon);

        JPanel sessionRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        sessionRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        sessionRow.add(morning);
        sessionRow.add(Box.createHorizontalStrut(8));
        sessionRow.add(afternoon);

        JLabel materialText = new JLabel("Optional materials");
        materialText.setFont(materialText.getFont().deriveFont(Font.BOLD));
        JCheckBox material = new JCheckBox("Materials kit (+30 TL)");
        material.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel feeRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        feeRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel feeTitle = new JLabel("Total fee");
        feeTitle.setFont(feeTitle.getFont().deriveFont(Font.BOLD));
        JLabel total = new JLabel("0 TL");
        total.setFont(total.getFont().deriveFont(Font.BOLD));
        feeRow.add(feeTitle);
        feeRow.add(Box.createHorizontalStrut(14));
        feeRow.add(total);

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        btnRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        JButton confirm = new JButton("Confirm");
        JButton clear = new JButton("Clear");
        btnRow.add(confirm);
        btnRow.add(Box.createHorizontalStrut(8));
        btnRow.add(clear);

        name.setAlignmentX(Component.LEFT_ALIGNMENT);
        writeName.setAlignmentX(Component.LEFT_ALIGNMENT);
        workshop.setAlignmentX(Component.LEFT_ALIGNMENT);
        workshopList.setAlignmentX(Component.LEFT_ALIGNMENT);
        session.setAlignmentX(Component.LEFT_ALIGNMENT);
        materialText.setAlignmentX(Component.LEFT_ALIGNMENT);

        midCol.add(session);
        midCol.add(Box.createVerticalStrut(4));
        midCol.add(sessionRow);
        midCol.add(Box.createVerticalStrut(10));
        midCol.add(materialText);
        midCol.add(Box.createVerticalStrut(4));
        midCol.add(material);
        midCol.add(Box.createVerticalStrut(12));
        midCol.add(feeRow);
        midCol.add(Box.createVerticalStrut(12));
        midCol.add(btnRow);

        // ================= SAĞ KOLON: SUMMARY & WARNING =================
        JPanel rightCol = new JPanel(new BorderLayout(0, 6));

        JLabel registrationSum = new JLabel("Registration summary");
        registrationSum.setFont(registrationSum.getFont().deriveFont(Font.BOLD));

        JTextArea summary = new JTextArea(8, 18);
        summary.setEditable(false);
        summary.setLineWrap(true);
        summary.setWrapStyleWord(true);
        JScrollPane summaryScroll = new JScrollPane(summary);

        JLabel warningLabel = new JLabel("");
        warningLabel.setForeground(Color.RED);

        rightCol.add(registrationSum, BorderLayout.NORTH);
        rightCol.add(summaryScroll, BorderLayout.CENTER);
        rightCol.add(warningLabel, BorderLayout.SOUTH);

        mainPanel.add(leftCol);
        mainPanel.add(midCol);
        mainPanel.add(rightCol);

        // ================= MANTIK & OLAYLAR =================
        final int[] currentFee = {0};

        workshopList.addActionListener(e -> {
            int fee = 0;
            String selected = (String) workshopList.getSelectedItem();

            if (selected != null) {
                switch (selected) {
                    case "Robotics 150 TL" -> fee = 150;
                    case "Design 100 TL" -> fee = 100;
                    case "Coding 120 TL" -> fee = 120;
                    default -> {
                    }
                }
            }

            if (material.isSelected()) {
                fee += 30;
            }

            currentFee[0] = fee;
            total.setText(currentFee[0] + " TL");
        });

        material.addItemListener(e -> {
            int fee = 0;
            String selected = (String) workshopList.getSelectedItem();

            if (selected != null) {
                switch (selected) {
                    case "Robotics 150 TL" -> fee = 150;
                    case "Design 100 TL" -> fee = 100;
                    case "Coding 120 TL" -> fee = 120;
                    default -> {
                    }
                }
            }

            if (material.isSelected()) {
                fee += 30;
            }

            currentFee[0] = fee;
            total.setText(currentFee[0] + " TL");
        });

        confirm.addActionListener(e -> {
            List<String> missing = new ArrayList<>();

            String participantName = writeName.getText().trim();
            if (participantName.isEmpty()) {
                missing.add("name");
            }

            String selectedItem = (String) workshopList.getSelectedItem();
            if (selectedItem == null) {
                missing.add("workshop");
            }

            String selectedSession = null;
            if (morning.isSelected()) {
                selectedSession = "Morning";
            } else if (afternoon.isSelected()) {
                selectedSession = "Afternoon";
            } else {
                missing.add("session");
            }

            if (!missing.isEmpty()) {
                warningLabel.setText("Missing: " + String.join(", ", missing));
                return;
            }

            warningLabel.setText("");
            String workshopName = selectedItem.split(" ")[0];
            String kitStatus = material.isSelected() ? "Yes" : "No";

            summary.setText(
                "Name: " + participantName + "\n" +
                "Workshop: " + workshopName + "\n" +
                "Session: " + selectedSession + "\n" +
                "Materials kit: " + kitStatus + "\n" +
                "Total fee: " + currentFee[0] + " TL"
            );
        });

        clear.addActionListener(e -> {
            writeName.setText("");
            workshopList.setSelectedIndex(-1);
            sessionBtn.clearSelection();
            material.setSelected(false);
            warningLabel.setText("");
            summary.setText("");

            currentFee[0] = 0;
            total.setText("0 TL");
        });

        frame.add(mainPanel);
        frame.setSize(680, 290);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}