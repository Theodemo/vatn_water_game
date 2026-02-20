package vatn.engine;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class QuestionParser {

    private static final String QUESTIONS_FILE = "inc/data/questions/samples_questions_replies";

    public static List<QuizQuestion> load() {
        List<QuizQuestion> questions = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(QUESTIONS_FILE))) {
            String line;
            String currentQuestion = null;
            List<String> currentAnswers = new ArrayList<>();

            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                // Skip header lines
                if (line.startsWith("Lorsque") || line.startsWith("On a donc") || line.startsWith("On va aussi")) {
                    continue;
                }

                if (line.matches("^[A-D] - .*")) {
                    currentAnswers.add(line.substring(line.indexOf("-") + 1).trim());

                    if (line.startsWith("D")) {
                        if (currentQuestion != null && currentAnswers.size() >= 3) {
                            questions.add(buildQuestion(currentQuestion, currentAnswers));
                        }
                        currentQuestion = null;
                        currentAnswers = new ArrayList<>();
                    }
                } else {
                    // Save previous question if it had only 3 answers (no D)
                    if (currentQuestion != null && currentAnswers.size() >= 3) {
                        questions.add(buildQuestion(currentQuestion, currentAnswers));
                        currentAnswers = new ArrayList<>();
                    }
                    currentQuestion = line;
                }
            }

            // Handle last question
            if (currentQuestion != null && currentAnswers.size() >= 3) {
                questions.add(buildQuestion(currentQuestion, currentAnswers));
            }

        } catch (IOException e) {
            System.err.println("Error loading questions: " + e.getMessage());
        }

        return questions;
    }

    private static QuizQuestion buildQuestion(String question, List<String> answers) {
        while (answers.size() < 4) {
            answers.add("Do nothing");
        }

        CountryResources[] impacts = {
            // A: Best decision
            new CountryResources(2.0, -0.5, 3, 8, 5, 5, 5),
            // B: Good decision
            new CountryResources(1.0, 0.0, 1, 4, 3, 3, 2),
            // C: Poor decision
            new CountryResources(-1.0, 0.5, -2, -5, -3, -2, -3),
            // D: Worst decision
            new CountryResources(-2.0, 1.0, -4, -10, -5, -4, -5)
        };

        return new QuizQuestion(question, answers.toArray(new String[0]), impacts);
    }
}
