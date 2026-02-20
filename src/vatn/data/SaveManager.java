package vatn.data;

import vatn.engine.CountryResources;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class SaveManager {

    private static final String DIRECTORY = "inc/data/saves";

    public void save(String name, CountryResources res) {
        String path = DIRECTORY + "/" + name + ".json";
        try (PrintWriter w = new PrintWriter(new FileWriter(path))) {
            w.println("{");
            w.println("  \"availableWater\": " + res.getAvailableWater() + ",");
            w.println("  \"requiredWater\": " + res.getRequiredWater() + ",");
            w.println("  \"population\": " + res.getPopulation() + ",");
            w.println("  \"satisfaction\": " + res.getSatisfaction() + ",");
            w.println("  \"food\": " + res.getFood() + ",");
            w.println("  \"electricity\": " + res.getElectricity() + ",");
            w.println("  \"housing\": " + res.getHousing() + ",");
            w.println("  \"daysSurvived\": " + res.getDaysSurvived());
            w.println("}");
        } catch (IOException e) {
            System.err.println("Error saving game: " + e.getMessage());
        }
    }

    public CountryResources load(String name) {
        // Try JSON first, then legacy
        File jsonFile = new File(DIRECTORY + "/" + name + ".json");
        if (jsonFile.exists()) return loadJson(jsonFile);

        File legacyFile = new File(DIRECTORY + "/" + name);
        if (legacyFile.exists()) return loadLegacy(legacyFile);

        return null;
    }

    private CountryResources loadJson(File file) {
        try (BufferedReader r = new BufferedReader(new FileReader(file))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = r.readLine()) != null) sb.append(line.trim());
            String json = sb.toString();

            double availWater = parseDouble(json, "availableWater");
            // Fallback for old save format
            if (availWater == 0) availWater = parseDouble(json, "availWater");

            CountryResources res = new CountryResources(
                availWater,
                parseDouble(json, "requiredWater"),
                (int) parseDouble(json, "population"),
                (int) Math.max(parseDouble(json, "satisfaction"), parseDouble(json, "satisfactionPop")),
                (int) Math.max(parseDouble(json, "food"), parseDouble(json, "foodQuantity")),
                (int) parseDouble(json, "electricity"),
                (int) parseDouble(json, "housing")
            );
            res.setDaysSurvived((int) parseDouble(json, "daysSurvived"));
            return res;
        } catch (IOException e) {
            System.err.println("Error loading JSON save: " + e.getMessage());
        }
        return null;
    }

    private CountryResources loadLegacy(File file) {
        try (BufferedReader r = new BufferedReader(new FileReader(file))) {
            CountryResources res = new CountryResources(
                Double.parseDouble(r.readLine().trim()),
                Double.parseDouble(r.readLine().trim()),
                Integer.parseInt(r.readLine().trim()),
                Integer.parseInt(r.readLine().trim()),
                Integer.parseInt(r.readLine().trim()),
                Integer.parseInt(r.readLine().trim()),
                Integer.parseInt(r.readLine().trim())
            );
            return res;
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error loading legacy save: " + e.getMessage());
        }
        return null;
    }

    private double parseDouble(String json, String key) {
        String search = "\"" + key + "\":";
        int idx = json.indexOf(search);
        if (idx == -1) return 0;
        idx += search.length();
        while (idx < json.length() && json.charAt(idx) == ' ') idx++;
        int end = idx;
        while (end < json.length() && (Character.isDigit(json.charAt(end))
                || json.charAt(end) == '.' || json.charAt(end) == '-')) end++;
        if (idx == end) return 0;
        return Double.parseDouble(json.substring(idx, end));
    }

    public void delete(String name) {
        new File(DIRECTORY + "/" + name + ".json").delete();
        new File(DIRECTORY + "/" + name).delete();
    }

    public List<Object[]> getAllSaves() {
        List<Object[]> saves = new ArrayList<>();
        File dir = new File(DIRECTORY);
        if (!dir.isDirectory()) return saves;

        File[] files = dir.listFiles();
        if (files == null) return saves;

        for (File file : files) {
            if (!file.isFile() || file.getName().equals("FolderMaintainer.txt")) continue;

            String name = file.getName();
            if (name.endsWith(".json")) name = name.substring(0, name.length() - 5);

            CountryResources res = load(name);
            if (res != null) {
                saves.add(new Object[]{name, res.getDaysSurvived()});
            }
        }

        saves.sort((a, b) -> Integer.compare((int) b[1], (int) a[1]));
        return saves;
    }
}
