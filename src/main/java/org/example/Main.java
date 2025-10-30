package main;

import droids.*;
import game.*;
import utils.FileManager;

import java.util.*;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final List<Droid> droids = new ArrayList<>();
    private static final FileManager fm = new FileManager();
    private static String lastBattleLog = "";

    public static void main(String[] args) {
        while(true) {
            System.out.println("\n=== МЕНЮ ГРИ «БИТВА ДРОЇДІВ» ===");
            System.out.println("1. Створити дроїда");
            System.out.println("2. Показати список дроїдів");
            System.out.println("3. Бій 1 на 1");
            System.out.println("4. Бій команда на команду");
            System.out.println("5. Записати останній бій у файл");
            System.out.println("6. Відтворити бій із файлу");
            System.out.println("0. Вийти");
            System.out.print("Ваш вибір: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {
                case 1 -> createDroid();
                case 2 -> showDroids();
                case 3 -> oneOnOne();
                case 4 -> teamBattle();
                case 5 -> fm.saveBattleLog(lastBattleLog);
                case 6 -> fm.readBattleLog();
                case 0 -> { System.out.println("Вихід..."); return; }
                default -> System.out.println("Невірний вибір!");
            }
        }
    }

    private static void createDroid() {
        System.out.println("Тип дроїда: 1-Attack, 2-Defender, 3-Healer");
        int t = sc.nextInt(); sc.nextLine();
        System.out.print("Ім'я: "); String name = sc.nextLine();

        Droid d = switch(t) {
            case 1 -> new AttackDroid(name);
            case 2 -> new DefenderDroid(name);
            case 3 -> new HealerDroid(name);
            default -> null;
        };

        if(d != null) { droids.add(d); System.out.println("Дроїд створений!"); }
        else System.out.println("Помилка!");
    }

    private static void showDroids() {
        if(droids.isEmpty()) { System.out.println("Список порожній."); return; }
        for(int i=0;i<droids.size();i++) System.out.println((i+1)+". "+droids.get(i));
    }

    private static void oneOnOne() {
        if(droids.size()<2) { System.out.println("Потрібно ≥2 дроїдів."); return; }
        showDroids();
        System.out.print("1-й дроїд: "); int a=sc.nextInt()-1;
        System.out.print("2-й дроїд: "); int b=sc.nextInt()-1;
        Battle battle = new Battle(droids.get(a), droids.get(b));
        lastBattleLog = battle.start();
    }

    private static void teamBattle() {
        if(droids.size()<4) { System.out.println("Потрібно ≥4 дроїдів."); return; }
        List<Droid> team1 = new ArrayList<>();
        List<Droid> team2 = new ArrayList<>();
        for(int i=0;i<droids.size();i++) {
            if(i%2==0) team1.add(droids.get(i));
            else team2.add(droids.get(i));
        }
        TeamBattle tb = new TeamBattle(team1, team2);
        lastBattleLog = tb.start();
    }
}
