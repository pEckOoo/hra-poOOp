package org.example.ConsoleSettings;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ConsoleGameControls implements GameOptions {
    private Scanner sc = new Scanner(System.in);

    @Override
    public String putPassword() {
        String password;
        System.out.println("Zadajte svoje heslo pre vstup do hry:");
        password = sc.nextLine().trim();

        Pattern pattern = Pattern.compile(" \\w{3,8} ");
        Matcher matcher = pattern.matcher(password);

        if (!matcher.matches()) {
            System.out.println("Neplatné heslo. Heslo musí být mezi 3 a 8 znaky a nesmí obsahovat mezery.");
            password = putPassword();
        }
        return password;
    }

    @Override
    public String choseWarrior() {
        System.out.println("Vyberte si svého válečníka:");
        System.out.println("A for Archer");
        System.out.println("D for Defender");
        System.out.println("M for Mage");
        System.out.println("T for Tank");
        System.out.println("H for Hunter");
        String choice = sc.nextLine().trim().toUpperCase();
        if (!choice.equals("A") && !choice.equals("D") && !choice.equals("M") && !choice.equals("T") && !choice.equals("H")) {
            System.out.println("Neplatný výběr. Zadejte A, D, M, T nebo H.");
            choice = choseWarrior();
        }
        return choseWarrior();
    }

    @Override
    public int setMoves() {
        System.out.println("Zadejte počet tahů pro tento souboj:");
        int pocetTahov = sc.nextInt();
        try {
            pocetTahov = sc.nextInt();
            sc.nextLine();
        } catch (Exception e) {
            System.out.println("Neplatný vstup. Zadejte číslo.");
            sc.nextLine();

        }
        return setMoves();
    }

    @Override
    public void printResultsofGame(Game game) {
        System.out.println("Výsledek souboje: %s", game.getWinner());
        sc.close();
    }

}
