package vatn.ui;

import vatn.App;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Path2D;
import java.util.List;

public class GraphPanel extends JPanel {

    private static final String[] LABELS = {
        "Water", "Population", "Satisfaction", "Food", "Electricity", "Housing"
    };
    private static final Color[] COLORS = {
        new Color(52, 152, 219),
        new Color(155, 89, 182),
        new Color(46, 204, 113),
        new Color(241, 196, 15),
        new Color(230, 126, 34),
        new Color(231, 76, 60)
    };

    private final List<double[]> history;
    private final boolean[] visible = {true, true, true, true, true, true};

    public GraphPanel(List<double[]> history) {
        this.history = history;
        setBackground(Color.WHITE);
        setLayout(new BorderLayout());

        // Back button
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        top.setBackground(Color.WHITE);
        JButton back = new JButton("Back to game");
        back.setFont(new Font("Arial", Font.PLAIN, 14));
        back.addActionListener(e -> App.getInstance().showScreen(App.SCREEN_GAME));
        top.add(back);
        add(top, BorderLayout.NORTH);

        // Chart
        add(new ChartArea(), BorderLayout.CENTER);

        // Legend
        JPanel legend = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        legend.setBackground(Color.WHITE);
        for (int i = 0; i < LABELS.length; i++) {
            final int idx = i;
            JCheckBox cb = new JCheckBox(LABELS[i], true);
            cb.setForeground(COLORS[i]);
            cb.setFont(new Font("Arial", Font.BOLD, 12));
            cb.addActionListener(e -> { visible[idx] = cb.isSelected(); repaint(); });
            legend.add(cb);
        }
        add(legend, BorderLayout.SOUTH);
    }

    private class ChartArea extends JPanel {
        ChartArea() { setBackground(Color.WHITE); }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (history == null || history.size() < 2) {
                g.setFont(new Font("Arial", Font.ITALIC, 16));
                g.setColor(Color.GRAY);
                g.drawString("Not enough data (play a few rounds)", 20, getHeight() / 2);
                return;
            }

            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int pad = 60, bottomPad = 30;
            int w = getWidth() - 2 * pad, h = getHeight() - pad - bottomPad;

            double max = 0;
            for (double[] s : history) for (double v : s) max = Math.max(max, Math.abs(v));
            if (max == 0) max = 100;

            // Grid
            g2.setStroke(new BasicStroke(1));
            for (int i = 0; i <= 5; i++) {
                int y = pad + h * i / 5;
                g2.setColor(new Color(230, 230, 230));
                g2.drawLine(pad, y, pad + w, y);
                g2.setColor(Color.GRAY);
                g2.setFont(new Font("Arial", Font.PLAIN, 10));
                g2.drawString(String.format("%.0f", max - max * 2 * i / 5), 5, y + 4);
            }

            // Axes
            g2.setColor(Color.DARK_GRAY);
            g2.setStroke(new BasicStroke(2));
            g2.drawLine(pad, pad, pad, pad + h);
            g2.drawLine(pad, pad + h, pad + w, pad + h);

            // X labels
            int n = history.size(), step = Math.max(1, n / 10);
            g2.setFont(new Font("Arial", Font.PLAIN, 10));
            for (int i = 0; i < n; i += step) {
                g2.drawString("D" + i, pad + w * i / (n - 1) - 5, pad + h + 20);
            }

            // Title
            g2.setFont(new Font("Arial", Font.BOLD, 14));
            g2.setColor(Color.DARK_GRAY);
            g2.drawString("Resource Evolution", pad, pad - 15);

            // Lines
            g2.setStroke(new BasicStroke(2.5f));
            for (int s = 0; s < LABELS.length; s++) {
                if (!visible[s]) continue;
                g2.setColor(COLORS[s]);
                Path2D path = new Path2D.Double();
                for (int i = 0; i < n; i++) {
                    double val = history.get(i)[s];
                    int x = pad + w * i / (n - 1);
                    int y = Math.max(pad, Math.min(pad + h, pad + h - (int) (val / max * h)));
                    if (i == 0) path.moveTo(x, y); else path.lineTo(x, y);
                }
                g2.draw(path);

                double last = history.get(n - 1)[s];
                int ly = Math.max(pad, Math.min(pad + h, pad + h - (int) (last / max * h)));
                g2.fillOval(pad + w - 4, ly - 4, 8, 8);
            }
        }
    }
}
