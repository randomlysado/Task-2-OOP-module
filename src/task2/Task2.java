package task2;

import java.util.Scanner;
import java.io.*;
import java.util.Date;

class Historical {

    int eventID;
    Date date;
    String event;
    String category;
    String place;
    String region;
    String country;
    String character;
    String characterRole;
    int startYear;
    int endYear;

    @Override
    public String toString() { // TODO: Implement Date and int covertion to String
        String result = "";
        return result;

    }

}

public class Task2 {

    static Historical[] historyList = new Historical[55];
    static File filePath = new File("src/data/historicalData.txt");
    static Scanner sc;

    public static void main(String[] args) throws Exception {

        loadData();
    }
// loads in data from histicaldata.txt into the historyList array, each index holds a HistoricalEvent obj

    static void loadData() throws Exception {
        for (int x = 0; x < historyList.length; x++) {
            historyList[x] = new Historical();
        }

        sc = new Scanner(filePath);
        int x = 0;
        while (sc.hasNext()) { // TODO: Modify to accomodate data type changes
            sc.useDelimiter("\\||\n+"); // changing the delimiter from whitespaces to | and also accept newlines to prevent appending next field to current
            historyList[x].eventID = sc.next();
            historyList[x].date = sc.next();
            historyList[x].event = sc.next();
            historyList[x].category = sc.next();
            historyList[x].place = sc.next();
            historyList[x].region = sc.next();
            historyList[x].country = sc.next();
            historyList[x].character = sc.next();
            historyList[x].characterRole = sc.next();
            historyList[x].startYear = sc.next();
            historyList[x].endYear = sc.next();
            x++;

        }
        //displayData();
    }

    static void displayData() {
        for (int x = 0; x < historyList.length; x++) {
            System.out.println("ID: " + historyList[x]);
            System.out.println("ID: " + historyList[x]);
            System.out.println("ID: " + historyList[x]);
            System.out.println("ID: " + historyList[x]);
            System.out.println("ID: " + historyList[x]);
            System.out.println("ID: " + historyList[x]);

        }

    }
}
