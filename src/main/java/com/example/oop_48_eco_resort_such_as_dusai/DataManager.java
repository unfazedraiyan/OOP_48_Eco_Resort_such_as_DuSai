package com.example.oop_48_eco_resort_such_as_dusai;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DataManager {

    @SuppressWarnings("unchecked")
    public static <T> List<T> getList(String dataFileName) {
        File file = new File(dataFileName);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream stream = new ObjectInputStream(
                new FileInputStream(dataFileName)
        )) {
            return (ArrayList<T>) stream.readObject();
        } catch (InvalidClassException | ClassNotFoundException | ClassCastException e) {
            // Old or incompatible data file (for example after a class was renamed):
            // ignore it and start with an empty list, the sample data will be created again.
            e.printStackTrace();
            return new ArrayList<>();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Error reading from file!");
        }
    }

    public static <T> void saveList(String dataFileName, List<T> list) {
        new File("data").mkdirs();
        try (ObjectOutputStream stream = new ObjectOutputStream(
                new FileOutputStream(dataFileName)
        )) {
            ArrayList<T> tempList = new ArrayList<>(list);
            stream.writeObject(tempList);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Could not save data to file");
        }
    }

    public static void saveText(String fileName, String text) {
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(text);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Could not save file");
        }
    }
}
