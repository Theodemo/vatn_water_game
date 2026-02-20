package vatn.engine;

public class QuizQuestion {
    private final String statement;
    private final String[] options;
    private final CountryResources[] impacts;

    public QuizQuestion(String statement, String[] options, CountryResources[] impacts) {
        this.statement = statement;
        this.options = options;
        this.impacts = impacts;
    }

    public String getStatement() { return statement; }
    public String[] getOptions() { return options; }
    public int getOptionCount() { return options.length; }
    public CountryResources getImpact(int index) { return impacts[index]; }
}
