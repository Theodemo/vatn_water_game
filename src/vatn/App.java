package vatn;

import vatn.ui.MenuPanel;

import javax.swing.*;
import java.awt.*;

public class App extends JFrame {

    private static App instance;
    private CardLayout cardLayout;
    private JPanel container;

    public static final String SCREEN_MENU = "menu";
    public static final String SCREEN_GAME = "game";
    public static final String SCREEN_RANK = "rank";
    public static final String SCREEN_GRAPH = "graph";

    public App() {
        super("VATN - Water Management Awareness Game");
        instance = this;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1080, 720);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        container = new JPanel(cardLayout);

        container.add(new MenuPanel(), SCREEN_MENU);

        add(container);
        showScreen(SCREEN_MENU);
        setVisible(true);
    }

    public static App getInstance() {
        return instance;
    }

    public void showScreen(String name) {
        cardLayout.show(container, name);
    }

    public void setScreen(String name, JPanel panel) {
        for (Component comp : container.getComponents()) {
            if (comp.getName() != null && comp.getName().equals(name)) {
                container.remove(comp);
                break;
            }
        }
        panel.setName(name);
        container.add(panel, name);
        cardLayout.show(container, name);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new App());
    }
}
