package vatn.ui;

import vatn.App;
import vatn.engine.CountryResources;
import vatn.engine.GameEngine;
import vatn.engine.QuizQuestion;

import java.awt.*;
import javax.swing.*;

public class GamePanel extends JPanel {

    private final GameEngine engine;
    private final JLabel titleLabel;
    private final JLabel waterLabel, reqWaterLabel, popLabel;
    private final JLabel satisfLabel, elecLabel, housingLabel, foodLabel;
    private final JLabel questionLabel;
    private final JRadioButton optA, optB, optC, optD;
    private final ButtonGroup group;

    public GamePanel(GameEngine engine) {
        this.engine = engine;
        setLayout(new BorderLayout());
        setBackground(new Color(170, 214, 243));

        // Title bar
        titleLabel = new JLabel("", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setOpaque(true);
        titleLabel.setBackground(new Color(41, 128, 185));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        // Left panel - Water
        JPanel left = createSidePanel("Water Resources");
        waterLabel = addLabel(left);
        reqWaterLabel = addLabel(left);
        popLabel = addLabel(left);
        add(left, BorderLayout.WEST);

        // Right panel - Indicators
        JPanel right = createSidePanel("Indicators");
        satisfLabel = addLabel(right);
        elecLabel = addLabel(right);
        housingLabel = addLabel(right);
        foodLabel = addLabel(right);
        add(right, BorderLayout.EAST);

        // Center - Question + answers
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBackground(new Color(170, 214, 243));
        center.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        questionLabel = new JLabel("");
        questionLabel.setFont(new Font("Arial", Font.ITALIC, 15));
        questionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        center.add(questionLabel);
        center.add(Box.createVerticalStrut(15));

        JPanel opts = new JPanel();
        opts.setLayout(new BoxLayout(opts, BoxLayout.Y_AXIS));
        opts.setBackground(new Color(170, 214, 243));
        opts.setAlignmentX(Component.LEFT_ALIGNMENT);

        optA = createRadio(); optB = createRadio();
        optC = createRadio(); optD = createRadio();
        group = new ButtonGroup();
        group.add(optA); group.add(optB); group.add(optC); group.add(optD);

        for (JRadioButton opt : new JRadioButton[]{optA, optB, optC, optD}) {
            opts.add(opt);
            opts.add(Box.createVerticalStrut(5));
        }

        center.add(opts);
        center.add(Box.createVerticalStrut(15));

        // Buttons
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        buttons.setBackground(new Color(170, 214, 243));
        buttons.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton submitBtn = styledButton("Submit", 160, new Color(39, 174, 96), Color.WHITE, 20);
        JButton saveBtn = styledButton("Save", 140, null, null, 16);
        JButton statsBtn = styledButton("Statistics", 150, null, null, 16);
        JButton menuBtn = styledButton("Menu", 110, null, null, 16);

        buttons.add(submitBtn);
        buttons.add(saveBtn);
        buttons.add(statsBtn);
        buttons.add(menuBtn);
        center.add(buttons);
        add(center, BorderLayout.CENTER);

        // Actions
        submitBtn.addActionListener(e -> {
            int sel = getSelected();
            if (sel == -1) {
                JOptionPane.showMessageDialog(this, "Please select an answer.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            engine.submitAnswer(sel);
            group.clearSelection();
            if (engine.isGameOver()) {
                handleGameOver();
            } else {
                refresh();
            }
        });

        saveBtn.addActionListener(e -> {
            engine.save();
            JOptionPane.showMessageDialog(this, "Game saved successfully!", "Save", JOptionPane.INFORMATION_MESSAGE);
        });

        statsBtn.addActionListener(e ->
            App.getInstance().setScreen(App.SCREEN_GRAPH, new GraphPanel(engine.getHistory()))
        );

        menuBtn.addActionListener(e -> {
            int c = JOptionPane.showConfirmDialog(this, "Save before leaving?", "Back to menu", JOptionPane.YES_NO_CANCEL_OPTION);
            if (c == JOptionPane.YES_OPTION) { engine.save(); App.getInstance().showScreen(App.SCREEN_MENU); }
            else if (c == JOptionPane.NO_OPTION) { App.getInstance().showScreen(App.SCREEN_MENU); }
        });

        refresh();
    }

    private JPanel createSidePanel(String header) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setPreferredSize(new Dimension(230, 10));
        panel.setBackground(new Color(214, 234, 248));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        JLabel h = new JLabel(header);
        h.setFont(new Font("Arial", Font.BOLD, 14));
        h.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(h);
        panel.add(Box.createVerticalStrut(10));
        return panel;
    }

    private JLabel addLabel(JPanel parent) {
        JLabel l = new JLabel("");
        l.setFont(new Font("Arial", Font.PLAIN, 13));
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        parent.add(l);
        parent.add(Box.createVerticalStrut(8));
        return l;
    }

    private JRadioButton createRadio() {
        JRadioButton r = new JRadioButton("");
        r.setFont(new Font("Arial", Font.PLAIN, 13));
        r.setBackground(new Color(170, 214, 243));
        return r;
    }

    private JButton styledButton(String text, int width, Color bg, Color fg, int fontSize) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, fontSize));
        btn.setPreferredSize(new Dimension(width, 50));
        if (bg != null) btn.setBackground(bg);
        if (fg != null) btn.setForeground(fg);
        return btn;
    }

    private int getSelected() {
        if (optA.isSelected()) return 0;
        if (optB.isSelected()) return 1;
        if (optC.isSelected()) return 2;
        if (optD.isSelected()) return 3;
        return -1;
    }

    private void refresh() {
        CountryResources r = engine.getResources();

        titleLabel.setText("VATN - Day " + engine.getCurrentDay() + " - " + engine.getPlayerName());

        waterLabel.setText("Available water: " + String.format("%.1f", r.getAvailableWater()) + " L");
        reqWaterLabel.setText("Required water: " + String.format("%.1f", r.getRequiredWater()) + " L");
        popLabel.setText("Population: " + r.getPopulation() + "M");

        satisfLabel.setText("Satisfaction: " + r.getSatisfaction() + "%");
        elecLabel.setText("Electricity: " + r.getElectricity() + "%");
        housingLabel.setText("Housing: " + r.getHousing() + "%");
        foodLabel.setText("Food: " + r.getFood() + "%");

        colorize(waterLabel, r.getAvailableWater(), 3, 7);
        colorize(satisfLabel, r.getSatisfaction(), 30, 60);
        colorize(foodLabel, r.getFood(), 30, 60);
        colorize(elecLabel, r.getElectricity(), 30, 60);
        colorize(housingLabel, r.getHousing(), 30, 60);

        QuizQuestion q = engine.getCurrentQuestion();
        questionLabel.setText("<html><p style='width:280px'>" + q.getStatement() + "</p></html>");

        String[] opts = q.getOptions();
        optA.setText("A: " + opts[0]);
        optB.setText("B: " + opts[1]);
        optC.setText("C: " + opts[2]);
        optD.setText("D: " + opts[3]);
        optD.setVisible(q.getOptionCount() >= 4);
    }

    private void colorize(JLabel label, double val, double red, double yellow) {
        if (val <= red) label.setForeground(new Color(192, 57, 43));
        else if (val <= yellow) label.setForeground(new Color(211, 84, 0));
        else label.setForeground(new Color(39, 174, 96));
    }

    private void handleGameOver() {
        engine.save();
        String cause = engine.getResources().getAvailableWater() <= 0
            ? "No more water available!" : "Population reduced to zero!";
        JOptionPane.showMessageDialog(this,
            "Your country collapsed after " + engine.getCurrentDay() + " days.\nCause: " + cause,
            "Game Over", JOptionPane.ERROR_MESSAGE);
        App.getInstance().setScreen(App.SCREEN_RANK, new RankPanel());
    }
}
