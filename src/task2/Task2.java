package task2;

import java.util.Scanner;
import java.util.ArrayList;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

class Historical {

    int eventID;
    LocalDate date;
    String event;
    String category;
    String place;
    String region;
    String country;
    String character;
    String characterRole;
    String startYear;
    String endYear;

    @Override
    public String toString() {
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String dateResult = this.date.format(dateFormat);
        StringBuilder sb = new StringBuilder();

        sb.append("ID: ").append(eventID).append("\n");
        sb.append("Date: ").append(dateResult).append("\n");
        sb.append("Event: ").append(event).append("\n");
        sb.append("Category: ").append(category).append("\n");
        sb.append("Place: ").append(place).append("\n");
        sb.append("Region: ").append(region).append("\n");
        sb.append("Country: ").append(country).append("\n");
        sb.append("Character: ").append(character).append("\n");
        sb.append("Character Role: ").append(characterRole).append("\n");
        sb.append("Start Year: ").append(startYear).append("\n");
        sb.append("End Year: ").append(endYear);

        return sb.toString();
    }
}

public class Task2 {

    enum DisplayMode {
        YEARRANGE,
        YEAR,
        REGCATE
    }
    static DisplayMode displayMode = DisplayMode.YEARRANGE;
    static Historical[] historyList = new Historical[55];
    static File filePath = new File("historicalData.txt");
    static Scanner sc;

    public static void main(String[] args) throws Exception {
        loadData();
        mainMenu();
    }

// loads in data from histicaldata.txt into the historyList array, each index holds a HistoricalEvent obj
    static void loadData() throws Exception {
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        for (int x = 0; x < historyList.length; x++) {
            historyList[x] = new Historical();
        }
        sc = new Scanner(filePath);
        int x = 0;
        while (sc.hasNext()) {
            sc.useDelimiter("\\||\n+"); // changing the delimiter from whitespaces to | and also accept newlines to prevent appending next field to current
            historyList[x].eventID = sc.nextInt();
            String date = sc.next();
            historyList[x].date = LocalDate.parse(date, dateFormat);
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
        sc.close();

    }

    static void mainMenu() {
        // 3 options: Select, Search and Exit program

        String opt = "";
        sc = new Scanner(System.in);
        while (!opt.equals("0")) {// Loop menu until Exit Program is chosen
            displayMainMenu();
            System.out.print("Option: ");
            opt = sc.next();
            switch (opt) {
                case "0":
                    System.exit(0);
                    break;
                case "1":
                    displayMode = DisplayMode.YEARRANGE;
                    searchTFMenu();

                    break;
                case "2":
                    displayMode = DisplayMode.YEAR;
                    searchYearMenu();
                    break;
                case "3":
                    displayMode = DisplayMode.REGCATE;
                    break;
            }

        }
    }

    static void displayMainMenu() {
        System.out.println("----History Codex----");
        System.out.println("Choose an Option:");
        System.out.println("List..................1");
        System.out.println("Select................2");
        System.out.println("Search................3");
        System.out.println("Exit..................0");
    }

    static void searchTFMenu() {
        boolean validDates = false;
        int sDate = 1066;
        int eDate = 2026;
        while (!validDates) {
            try {
                System.out.print("Start Year:> ");
                sDate = sc.nextInt();
                System.out.print(" End Year :> ");
                eDate = sc.nextInt();
                validDates = true;
            } catch (Exception e) {
                System.out.println(e.toString());
                validDates = false;
            }
        }

        searchTimeFrame(sDate, eDate);
    }

    static void searchTimeFrame(int sDate, int eDate) {
        ArrayList<Historical> newHistoryList = new ArrayList<>();
        for (int x = 0; x < historyList.length; x++) {
            if (historyList[x].date.getYear() >= sDate && historyList[x].date.getYear() <= eDate) {
                newHistoryList.add(historyList[x]);
            }
        }
        Historical[] newHistoryArray = new Historical[newHistoryList.size()];
        for (int x = 0; x < newHistoryArray.length; x++) {
            newHistoryArray[x] = newHistoryList.get(x);
        }
        displayData(newHistoryArray);
    }

    static void searchYearMenu() {
        boolean validDates = false;
        int date = 1066;
        while (!validDates) {
            try {
                System.out.print("Year :> ");
                date = sc.nextInt();
                validDates = true;
            } catch (Exception e) {
                System.out.println(e.toString());
                validDates = false;
            }
        }
        searchYear(date);
    }

    static void searchYear(int date) {
        ArrayList<Historical> newHistoryList = new ArrayList<>();
        for (int x = 0; x < historyList.length; x++) {
            if (historyList[x].date.getYear() == date) {
                newHistoryList.add(historyList[x]);
            }
        }
        Historical[] newHistoryArray = new Historical[newHistoryList.size()];
        for (int x = 0; x < newHistoryArray.length; x++) {
            newHistoryArray[x] = newHistoryList.get(x);
        }

        displayData(newHistoryArray);

    }

    static void displayData(Historical[] history) {
        System.out.println("-".repeat(93));
        System.out.printf("|%-6s|%-7s|%-50s|%-20s|%n",
                "Year", "EventID", "Event", "Region");
        System.out.println("-".repeat(93));
        for (int x = 0; x < history.length; x++) {
            System.out.printf("|%-6s|%-7s|%-50s|%-20s|%n",
                    history[x].startYear, history[x].eventID, history[x].event, history[x].region);
        }
        System.out.println("-".repeat(93));

    }
}
