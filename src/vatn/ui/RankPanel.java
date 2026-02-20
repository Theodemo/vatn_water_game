package vatn.ui;

import vatn.App;
import vatn.data.SaveManager;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class RankPanel extends JPanel {

    public RankPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(170, 214, 243));

        // Header
        JLabel title = new JLabel("Rankings", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(41, 128, 185));
        title.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        add(title, BorderLayout.NORTH);

        // List
        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(new Color(214, 234, 248));
        listPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        List<Object[]> saves = new SaveManager().getAllSaves();

        if (saves.isEmpty()) {
            JLabel empty = new JLabel("No saved games yet.");
            empty.setFont(new Font("Arial", Font.ITALIC, 16));
            empty.setAlignmentX(Component.CENTER_ALIGNMENT);
            listPanel.add(empty);
        } else {
            int rank = 1;
            for (Object[] save : saves) {
                String name = (String) save[0];
                int days = (int) save[1];
                String prefix = rank <= 3 ? "#" + rank + " " : "";

                JLabel label = new JLabel(prefix + rank + ". " + name + " - " + days + " days");
                label.setFont(rank <= 3 ? new Font("Arial", Font.BOLD, 18) : new Font("Arial", Font.PLAIN, 16));
                label.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
                label.setAlignmentX(Component.LEFT_ALIGNMENT);
                listPanel.add(label);
                rank++;
            }
        }

        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        add(scroll, BorderLayout.CENTER);

        // Back button
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        bottom.setBackground(new Color(170, 214, 243));
        JButton menuBtn = new JButton("Main Menu");
        menuBtn.setFont(new Font("Arial", Font.PLAIN, 16));
        menuBtn.setPreferredSize(new Dimension(180, 35));
        menuBtn.addActionListener(e -> App.getInstance().showScreen(App.SCREEN_MENU));
        bottom.add(menuBtn);
        add(bottom, BorderLayout.SOUTH);
    }
}
