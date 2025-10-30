package utils;

import java.io.*;

public class FileManager {
    public void saveBattleLog(String log) {
        if(log == null || log.isEmpty()) return;
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("battle_log.txt"))) {
            writer.write(log);
            System.out.println("Бій збережено у battle_log.txt");
        } catch(IOException e) {
            System.out.println("Помилка запису: " + e.getMessage());
        }
    }

    public void readBattleLog() {
        try(BufferedReader reader = new BufferedReader(new FileReader("battle_log.txt"))) {
            String line;
            System.out.println("\n--- Відтворення бою ---");
            while((line = reader.readLine()) != null) System.out.println(line);
        } catch(IOException e) {
            System.out.println("Помилка читання: " + e.getMessage());
        }
    }
}

