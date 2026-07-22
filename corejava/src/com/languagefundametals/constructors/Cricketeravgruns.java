package com.languagefundametals.constructors;

import java.util.Scanner;

public class Cricketeravgruns {

    String cname;
    int mplayed;
    int truns;

    Cricketeravgruns(String cname, int mplayed, int truns) {
        this.cname = cname;
        this.mplayed = mplayed;
        this.truns = truns;
    }

    void avg(int odiRuns, int odiMatches) {

        int overallAvg = truns / mplayed;

        int testRuns = truns - odiRuns;
        int testMatches = mplayed - odiMatches;

        System.out.println("\n----- Player Details -----");
        System.out.println("Player Name      : " + cname);
        System.out.println("Total Matches    : " + mplayed);
        System.out.println("Total Runs       : " + truns);
        System.out.println("Overall Average  : " + overallAvg);

        System.out.println("\n----- Test Career -----");
        System.out.println("Test Matches     : " + testMatches);
        System.out.println("Test Runs        : " + testRuns);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Player Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Total Matches: ");
        int totalMatches = sc.nextInt();

        System.out.print("Enter Total Runs: ");
        int totalRuns = sc.nextInt();

        System.out.print("Enter ODI Matches: ");
        int odiMatches = sc.nextInt();

        System.out.print("Enter ODI Runs: ");
        int odiRuns = sc.nextInt();

        Cricketeravgruns c = new Cricketeravgruns(name, totalMatches, totalRuns);

        c.avg(odiRuns, odiMatches);

        sc.close();
    }
}

