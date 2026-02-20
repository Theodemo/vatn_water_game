package vatn.ui;

import vatn.App;
import vatn.data.SaveManager;
import vatn.engine.CountryResources;
import vatn.engine.GameEngine;

import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

public class MenuPanel extends JPanel {

    private String playerName;

    public MenuPanel() {
        setBackground(new Color(170, 214, 243));
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        Font btnFont = new Font("Arial", Font.PLAIN, 20);

        // Title
        JLabel title = new JLabel("VATN");
        title.setFont(new Font("Arial", Font.BOLD, 60));
        title.setForeground(new Color(41, 128, 185));
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(0, 0, 20, 0);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 3;
        add(title, gbc);

        // Subtitle
        JLabel subtitle = new JLabel("Water Management Awareness Game");
        subtitle.setFont(new Font("Arial", Font.ITALIC, 16));
        subtitle.setForeground(new Color(52, 73, 94));
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 40, 0);
        add(subtitle, gbc);

        // Name input
        gbc.gridwidth = 1;
        JTextField nameField = new JTextField("Enter your name");
        nameField.setFont(new Font("Arial", Font.PLAIN, 16));
        nameField.setPreferredSize(new Dimension(200, 35));
        nameField.setForeground(Color.GRAY);
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.insets = new Insets(0, 10, 30, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(nameField, gbc);

        JButton confirmBtn = new JButton("Confirm");
        confirmBtn.setFont(btnFont);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.NONE;
        gbc.insets = new Insets(0, 5, 30, 10);
        add(confirmBtn, gbc);

        JLabel nameStatus = new JLabel("");
        nameStatus.setFont(new Font("Arial", Font.ITALIC, 14));
        gbc.gridx = 2;
        add(nameStatus, gbc);

        // Buttons
        gbc.gridwidth = 3; gbc.gridx = 0;
        gbc.fill = GridBagConstraints.NONE;

        JButton newGameBtn = new JButton("New Game");
        newGameBtn.setFont(btnFont);
        newGameBtn.setPreferredSize(new Dimension(250, 45));
        gbc.gridy = 3; gbc.insets = new Insets(0, 0, 15, 0);
        add(newGameBtn, gbc);

        JButton resumeBtn = new JButton("Resume Game");
        resumeBtn.setFont(btnFont);
        resumeBtn.setPreferredSize(new Dimension(250, 45));
        gbc.gridy = 4;
        add(resumeBtn, gbc);

        JButton rankBtn = new JButton("Rankings");
        rankBtn.setFont(btnFont);
        rankBtn.setPreferredSize(new Dimension(250, 45));
        gbc.gridy = 5;
        add(rankBtn, gbc);

        // Placeholder behavior
        nameField.addFocusListener(new FocusListener() {
            public void focusGained(FocusEvent e) {
                if (nameField.getText().equals("Enter your name")) {
                    nameField.setText("");
                    nameField.setForeground(Color.BLACK);
                }
            }
            public void focusLost(FocusEvent e) {
                if (nameField.getText().isEmpty()) {
                    nameField.setText("Enter your name");
                    nameField.setForeground(Color.GRAY);
                }
            }
        });

        confirmBtn.addActionListener(e -> {
            String input = nameField.getText().trim();
            if (!input.isEmpty() && !input.equals("Enter your name")) {
                playerName = input;
                nameStatus.setText("Player: " + playerName);
                nameStatus.setForeground(new Color(39, 174, 96));
            } else {
                JOptionPane.showMessageDialog(this, "Please enter a valid name.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        nameField.addActionListener(e -> confirmBtn.doClick());

        newGameBtn.addActionListener(e -> {
            if (!isNameValid()) return;
            App.getInstance().setScreen(App.SCREEN_GAME, new GamePanel(new GameEngine(playerName)));
        });

        resumeBtn.addActionListener(e -> {
            if (!isNameValid()) return;
            CountryResources res = new SaveManager().load(playerName);
            if (res != null) {
                App.getInstance().setScreen(App.SCREEN_GAME,
                    new GamePanel(new GameEngine(playerName, res, res.getDaysSurvived())));
            } else {
                JOptionPane.showMessageDialog(this,
                    "No save found for \"" + playerName + "\".", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        rankBtn.addActionListener(e -> App.getInstance().setScreen(App.SCREEN_RANK, new RankPanel()));
    }

    private boolean isNameValid() {
        if (playerName == null || playerName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter and confirm a name first.", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }
}
