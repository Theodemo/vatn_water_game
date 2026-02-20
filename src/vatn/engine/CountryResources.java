package vatn.engine;

public class CountryResources {
    private double availableWater;
    private double requiredWater;
    private int population;
    private int satisfaction;
    private int food;
    private int electricity;
    private int housing;
    private int daysSurvived;

    public CountryResources(double availableWater, double requiredWater, int population,
                            int satisfaction, int food, int electricity, int housing) {
        this.availableWater = availableWater;
        this.requiredWater = requiredWater;
        this.population = population;
        this.satisfaction = satisfaction;
        this.food = food;
        this.electricity = electricity;
        this.housing = housing;
        this.daysSurvived = 0;
    }

    public double getAvailableWater() { return availableWater; }
    public void setAvailableWater(double v) { this.availableWater = v; }

    public double getRequiredWater() { return requiredWater; }
    public void setRequiredWater(double v) { this.requiredWater = v; }

    public int getPopulation() { return population; }
    public void setPopulation(int v) { this.population = v; }

    public int getSatisfaction() { return satisfaction; }
    public void setSatisfaction(int v) { this.satisfaction = v; }

    public int getFood() { return food; }
    public void setFood(int v) { this.food = v; }

    public int getElectricity() { return electricity; }
    public void setElectricity(int v) { this.electricity = v; }

    public int getHousing() { return housing; }
    public void setHousing(int v) { this.housing = v; }

    public int getDaysSurvived() { return daysSurvived; }
    public void setDaysSurvived(int v) { this.daysSurvived = v; }

    public void applyChanges(CountryResources delta) {
        this.availableWater += delta.availableWater;
        this.requiredWater += delta.requiredWater;
        this.population += delta.population;
        this.satisfaction += delta.satisfaction;
        this.food += delta.food;
        this.electricity += delta.electricity;
        this.housing += delta.housing;
    }

    public boolean isGameOver() {
        return availableWater <= 0 || population <= 0;
    }

    public void clamp() {
        satisfaction = Math.max(0, Math.min(100, satisfaction));
        food = Math.max(0, Math.min(100, food));
        electricity = Math.max(0, Math.min(100, electricity));
        housing = Math.max(0, Math.min(100, housing));
        if (population < 0) population = 0;
        if (availableWater < 0) availableWater = 0;
    }
}
