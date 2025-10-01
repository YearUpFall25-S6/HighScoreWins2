package com.pluralsight;

public class Main {
    public static void main(String[] args) {

        String namesAndScores = "Slytherin:Gryffindor|24:59";
        System.out.println(namesAndScores);

        String[] namesAndScoresParts = namesAndScores.split("\\|");

        String namesCode = namesAndScoresParts[0];
        String scoresCode = namesAndScoresParts[1];
        System.out.println(namesCode);
        System.out.println(scoresCode);


        String[] names = namesCode.split("\\:");

        String name1 = names[0];
        String name2 = names[1];

        String[] scores = scoresCode.split("\\:");

        int score1 = Integer.parseInt(scores[0]);
        int score2 = Integer.parseInt(scores[1]);


        if(score1 == score2){
            System.out.println("It's a tie!");
        }
        else if(score1 > score2){
            System.out.println(name1 + " wins!");
        }
        else{
            System.out.println(name2 + " wins!");
        }

    }
}