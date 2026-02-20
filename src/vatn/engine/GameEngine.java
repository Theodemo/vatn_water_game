package vatn.engine;

import vatn.data.SaveManager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameEngine {

    private final String playerName;
    private final CountryResources resources;
    private final List<QuizQuestion> questions;
    private final List<double[]> history;
    private final SaveManager saveManager;
    private int questionIndex;
    private boolean gameOver;

    public GameEngine(String playerName) {
        this(playerName, new CountryResources(10.0, 10.0, 60, 100, 100, 100, 100), 0);
    }

    public GameEngine(String playerName, CountryResources resources, int startDay) {
        this.playerName = playerName;
        this.resources = resources;
        this.resources.setDaysSurvived(startDay);
        this.questions = QuestionParser.load();
        Collections.shuffle(this.questions);
        this.questionIndex = 0;
        this.gameOver = false;
        this.history = new ArrayList<>();
        this.saveManager = new SaveManager();
        recordSnapshot();
    }

    private void recordSnapshot() {
        history.add(new double[]{
            resources.getAvailableWater(),
            resources.getPopulation(),
            resources.getSatisfaction(),
            resources.getFood(),
            resources.getElectricity(),
            resources.getHousing()
        });
    }

    public QuizQuestion getCurrentQuestion() {
        if (questionIndex >= questions.size()) {
            Collections.shuffle(questions);
            questionIndex = 0;
        }
        return questions.get(questionIndex);
    }

    public void submitAnswer(int answerIndex) {
        CountryResources impact = getCurrentQuestion().getImpact(answerIndex);
        resources.applyChanges(impact);
        resources.clamp();
        resources.setDaysSurvived(resources.getDaysSurvived() + 1);
        questionIndex++;
        recordSnapshot();

        if (resources.isGameOver()) {
            gameOver = true;
        }
    }

    public void save() {
        saveManager.save(playerName, resources);
    }

    public boolean isGameOver() { return gameOver; }
    public CountryResources getResources() { return resources; }
    public String getPlayerName() { return playerName; }
    public int getCurrentDay() { return resources.getDaysSurvived(); }
    public List<double[]> getHistory() { return history; }
}
