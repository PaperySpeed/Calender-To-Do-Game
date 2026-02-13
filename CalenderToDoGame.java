import java.util.Scanner;
import java.util.ArrayList;
import java.io.IOException;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.File;
/**
 * <p>
 * This is The Calender To Do game where you create a warrior that goes on a journey completing task to defeat a final boss.
 * @version 5.0
 * </p>
 */
public class CalenderToDoGame{
    public static void main(String[] args){
        Scanner stdinScanner = new Scanner (System.in); //Creates Scanner
        String userInput = ""; //Creates string variables
        String playerName ="";
        String bossName = "";
        int userInputNum = 0; //Creates int variables
        int mainCounter = 0;
        int monthCounter = 0;
        int februaryCounter = 0;
        int dayCounter = 1;
        int gameCounter = 0;
        int taskCounter = 0;
        int taskArrCounter = 0;
        int quitCounter = 0;
        int saveCounter = 0;
        int monsterCounter = 0;
        int monthLength = 0;
        int notFinishedTaskCounter = 0;
        int healthLost = 0;
        int randomNumInt = 0;
        double maxHealth = 10.0; //Creates double variables 
        double damagePlaceHolder = 0.0; 
        double randomNumDouble = 0.0;
        FileWriter out = null;  //Creates file variables
        BufferedReader reader = null;
        File inputFileObj = new File("gamesave.txt");
        ArrayList<String> monsterNames = new ArrayList <String>(); //Creates Array Lists
        ArrayList<Person> monsters = new ArrayList <Person>();
        
        System.out.println("Welcome to the Calender To Do Game" + "\n");
        while (mainCounter < 1){
            System.out.println("Select an option");
            System.out.println("1) Start");
            System.out.println("2) Load");
            System.out.println("3) Quit");
            userInput = stdinScanner.nextLine();
            if (userInput.equals("1")){ //Starts the game
                Player MainCharacter = new Player(playerName, maxHealth);
                Monster FinalBoss = new Monster(bossName, damagePlaceHolder);
                if(dayCounter > 1){ //To start the game if there is a save
                    System.out.println("Save loaded" + "\n");
                }else{ //Gets the information needed to start the game
                    monthCounter = 0;
                    while (monthCounter < 1){ 
                        System.out.println("Please select a month:");
                        System.out.println("1)January");
                        System.out.println("2)February");
                        System.out.println("3)March");
                        System.out.println("4)April");
                        System.out.println("5)May");
                        System.out.println("6)June");
                        System.out.println("7)July");
                        System.out.println("8)August");
                        System.out.println("9)September");
                        System.out.println("10)October");
                        System.out.println("11)November");
                        System.out.println("12)December" + "\n");
                        userInput = stdinScanner.nextLine();
                        if(userInput.equals("1") || userInput.equals("3") || userInput.equals("5") || userInput.equals("7") || userInput.equals("8") || userInput.equals("10") || userInput.equals("12")){
                            monthLength = 32;
                            monthCounter = 1;
                        }else if (userInput.equals("4") || userInput.equals("6") || userInput.equals("9") || userInput.equals("11")){
                            monthLength = 31;
                            monthCounter = 1;
                        }else if (userInput.equals("2")){
                            februaryCounter = 0;
                            while(februaryCounter < 1){
                                System.out.println("Is it leap year:");
                                System.out.println("1)Yes");
                                System.out.println("2)No" + "\n");
                                userInput = stdinScanner.nextLine();
                                if(userInput.equals("1")){
                                    monthLength = 30;
                                    februaryCounter = 1;
                                }else if (userInput.equals("2")){
                                    monthLength = 29;
                                    februaryCounter = 1;
                                }else{
                                    System.out.println("Sorry, " + userInput + " is not a valid input" + "\n");
                                }
                            }
                            monthCounter = 1;
                        }else {
                            System.out.println("Sorry, " + userInput + " is not a valid input" + "\n");
                        }
                    }
                    System.out.println("Please enter the main character's name:");
                    userInput = stdinScanner.nextLine();
                    System.out.println("You entered: " + userInput);
                    MainCharacter.setName(userInput);
                    System.out.println("Please enter a creature name:");
                    userInput = stdinScanner.nextLine();
                    monsterNames.add(userInput);
                    System.out.println("Please enter another creature name:");
                    userInput = stdinScanner.nextLine();
                    monsterNames.add(userInput);
                    System.out.println("Please enter another creature name: (This is the last one)");
                    userInput = stdinScanner.nextLine();
                    monsterNames.add(userInput);
                    System.out.println("JK, Please enter one more creature name:");
                    userInput = stdinScanner.nextLine();
                    monsterNames.add(userInput);
                    randomNumDouble = Math.round(Math.random() * 3);
                    randomNumInt = (int) randomNumDouble;
                    FinalBoss.setName(monsterNames.get(randomNumInt));
                    System.out.println("Thank you. Now we can begin.");
                    System.out.println("There was a traveling warrior by the name of " + MainCharacter.getName() + ".");
                    System.out.println("His goal was to defeat the " + FinalBoss.getName() + " of Varadel.");
                    System.out.println("It will be a " + (monthLength - 1) + " day journey.");
                    System.out.println("The journey begins now." + "\n");
                    MainCharacter.setHealth(maxHealth);
                }
                while(dayCounter < monthLength){ //game loop to iterate each day
                    System.out.println("Welcome to day " + dayCounter + " of your journey");
                    taskArrCounter = 0;
                    while(taskArrCounter < 1){
                        System.out.println("How many tasks do you have:");
                        try{
                            userInputNum = Integer.parseInt(stdinScanner.nextLine());
                            taskArrCounter = 1;
                        }catch (NumberFormatException e){
                            System.out.println("Sorry, " + userInputNum + " is not a valid input");
                        } 
                    }
                    String[] dailyTasks = new String[userInputNum];
                    for(int i = 0; i < userInputNum; i++){
                        System.out.println("Please enter task number " + (i + 1) + ":");
                        userInput = stdinScanner.nextLine();
                        dailyTasks[i] = userInput;
                    }
                    gameCounter = 0;
                    while(gameCounter < 1){
                        System.out.println("Please select an option:");
                        System.out.println("1)Finish a task");
                        System.out.println("2)Remaining tasks");
                        System.out.println("3)HP");
                        System.out.println("4)Enter the night");
                        System.out.println("5)Last night's encounters");
                        System.out.println("6)Save");
                        System.out.println("7)Quit" + "\n");
                        userInput = stdinScanner.nextLine();
                        if(userInput.equals("1")){ //To remove a task from the task list
                            taskCounter = 0;
                            for(int i = 0; i < dailyTasks.length; i++){
                                if(dailyTasks[i].equals("")){
                                    taskCounter = taskCounter + 1;
                                }
                            }
                            if (taskCounter == dailyTasks.length){
                                System.out.println("There are no task to do");
                            }else{
                                taskCounter = 0;
                                System.out.println("Please enter a task to complete:");
                                userInput = stdinScanner.nextLine();
                                for(int i = 0; i < dailyTasks.length; i++){
                                    if (userInput.equals(dailyTasks[i])){
                                       dailyTasks[i] = "";
                                       taskCounter = 1;
                                       randomNumDouble = Math.round(Math.random() * 2);
                                       if(randomNumDouble == 2){
                                           System.out.println(MainCharacter.getName() + " has gained one max health point");
                                           maxHealth = maxHealth + 1;
                                           MainCharacter.setHealth(maxHealth);
                                       }
                                    }
                                }
                                if(taskCounter == 0){
                                    System.out.println("Sorry, " + userInput + " was not found" + "\n");
                                }
                                System.out.println("\n");
                            }
                        }else if(userInput.equals("2")){ // To view all remaing task
                            if(dailyTasks.length != 0){
                                taskCounter = 0;
                                for(int i = 0; i < dailyTasks.length; i++){
                                    if(dailyTasks[i].equals("")){
                                        taskCounter = taskCounter + 1;
                                    }
                                }
                                if(taskCounter == dailyTasks.length){
                                    System.out.println("There are no tasks to do");
                                }else{
                                    for(int i = 0; i < dailyTasks.length; i++){
                                        System.out.println((i + 1) + " " + dailyTasks[i]);
                                    }
                                }
                            }else{
                               System.out.println("There are no tasks");
                            }
                            System.out.println("\n");
                        }else if(userInput.equals("3")){ // To print out HP
                           System.out.println("You have " + MainCharacter.getHealth() + " HP" + "\n");
                        }else if(userInput.equals("4")){ // Runs the night with possible creature encounters
                            monsters.clear();
                            taskCounter = 0;
                            for(int i = 0; i < dailyTasks.length; i++){
                                if(dailyTasks[i].equals("")){
                                   taskCounter = taskCounter + 1;
                                }
                            }
                            System.out.println("You finished " + taskCounter + " of your " + dailyTasks.length + " tasks");
                            if(taskCounter == dailyTasks.length || dailyTasks.length == 0){
                                System.out.println("Yay, you completed all your task");
                            }else if(taskCounter < dailyTasks.length){
                                notFinishedTaskCounter = dailyTasks.length - taskCounter;
                                System.out.println("You had " + notFinishedTaskCounter + " tasks remaining");
                                for(int i = 0; i < notFinishedTaskCounter; i++){
                                    randomNumDouble = Math.round(Math.random() * 2);
                                    if(randomNumDouble == 2){
                                        MainCharacter.setHealth(MainCharacter.getHealth() - 1);
                                        healthLost = healthLost + 1;
                                    }
                                }
                                System.out.println("You lost " + healthLost + " HP");
                            }else if(taskCounter == 0 && dailyTasks.length != 0){
                                System.out.println("You didn't complete any of your tasks");
                                System.out.println("You caught a deadly sickness and died");
                                System.out.println("Game Over");
                                System.exit(1);
                            }
                            if(dayCounter < monthLength - 1){
                                randomNumDouble = Math.round(Math.random() * 2);
                                if(randomNumDouble == 0 || randomNumDouble == 1){ //Night with one creature encounter
                                    Monster Monster1 = new Monster();
                                    randomNumDouble = Math.round(Math.random() * 3);
                                    randomNumInt = (int) randomNumDouble;
                                    Monster1.setName(monsterNames.get(randomNumInt));
                                    if(dayCounter < 10){
                                        Monster1.setDamage(Math.round(Math.random() * 5));
                                        monsters.add(Monster1);
                                    }else if(dayCounter > 9 && dayCounter < 20){
                                        Monster1.setDamage(Math.round(Math.random() * 10));
                                        monsters.add(Monster1);
                                    }else if(dayCounter > 19 && dayCounter <= monthLength - 1){
                                        Monster1.setDamage(Math.round(Math.random() * 15));
                                        monsters.add(Monster1);
                                    }
                                    System.out.println("You sleep thorugh part of the night and her a sound that wakes you up");
                                    System.out.println("You walk outside of your tent and you see a "+ Monster1.getName());
                                    System.out.println("The " + Monster1.getName() + " walks towards you");
                                    System.out.println("The " + Monster1.getName() + " goes for an attack and does " + Monster1.getDamage() + " to you");
                                    MainCharacter.setHealth(MainCharacter.getHealth() - Monster1.getDamage());
                                    if(MainCharacter.getHealth() <= 0){
                                        System.out.println("You died to the " + Monster1.getName() + "'s attack");
                                        System.out.println("Game over");
                                        System.exit(1);
                                    }
                                    System.out.println("You fight back and killed the " + Monster1.getName());
                                    System.out.println("You go back to your tent and sleep for the rest of the night" + "\n");
                                }else{ // Night with 2 creature encounters
                                    Monster Monster1 = new Monster();
                                    Monster Monster2 = new Monster();
                                    randomNumDouble = Math.round(Math.random() * 3);
                                    randomNumInt = (int) randomNumDouble;
                                    Monster1.setName(monsterNames.get(randomNumInt));
                                    randomNumDouble = Math.round(Math.random() * 3);
                                    randomNumInt = (int) randomNumDouble;
                                    Monster2.setName(monsterNames.get(randomNumInt));
                                    if(dayCounter < 10){
                                        Monster1.setDamage(Math.round(Math.random() * 5));
                                        Monster2.setDamage(Math.round(Math.random() * 5));
                                        monsters.add(Monster1);
                                        monsters.add(Monster2);
                                    }else if(dayCounter > 9 && dayCounter < 20){
                                        Monster1.setDamage(Math.round(Math.random() * 10));
                                        Monster2.setDamage(Math.round(Math.random() * 10));
                                        monsters.add(Monster1);
                                        monsters.add(Monster2);
                                    }else if(dayCounter > 19 && dayCounter <= monthLength - 1){
                                        Monster1.setDamage(Math.round(Math.random() * 15));
                                        Monster2.setDamage(Math.round(Math.random() * 15));
                                        monsters.add(Monster1);
                                        monsters.add(Monster2);
                                    }
                                    System.out.println("You sleep thorugh part of the night and her a sound that wakes you up");
                                    System.out.println("You walk outside of your tent and you see a "+ Monster1.getName() + " and " + Monster2.getName());
                                    System.out.println("The " + Monster1.getName() + " and " + Monster2.getName() + " walks towards you");
                                    System.out.println("The " + Monster1.getName() + " goes for an attack and does " + Monster1.getDamage() + " damage to you");
                                    MainCharacter.setHealth(MainCharacter.getHealth() - Monster1.getDamage());
                                    if(MainCharacter.getHealth() <= 0){
                                        System.out.println("You died to the " + Monster1.getName() + "'s attack");
                                        System.out.println("Game over");
                                        System.exit(1);
                                    }
                                    System.out.println("Now the " + Monster2.getName() + " goes for an attack and does " + Monster2.getDamage() + " damage to you");
                                    MainCharacter.setHealth(MainCharacter.getHealth() - Monster2.getDamage());
                                    if(MainCharacter.getHealth() <= 0){
                                        System.out.println("You died to the " + Monster2.getName() + "'s attack");
                                        System.out.println("Game over");
                                        System.exit(1);
                                    }
                                    System.out.println("You fight back and killed " + Monster1.getName() + " and " + Monster2.getName());
                                    System.out.println("You go back to your tent and sleep for the rest of the night" + "\n");
                                }
                            }else{ // For the final boss
                                System.out.println("You have reached the town of ");
                                System.out.println("You see the " + FinalBoss.getName() + " of Varadel");
                                System.out.println("He sees you and goes running at you for an attack");
                                FinalBoss.setDamage(Math.round(Math.random() * 20));
                                System.out.println("The " + FinalBoss.getName() + " of Varadel does " + FinalBoss.getDamage() + " damage to you");
                                MainCharacter.setHealth(MainCharacter.getHealth() - FinalBoss.getDamage());
                                if(MainCharacter.getHealth() <= 0){
                                    System.out.println("You died to the " + FinalBoss.getName() + " of Varadel's attack");
                                    System.out.println("Game over");
                                    System.exit(1);
                                }
                                System.out.println("You survived that hit and you go in for your first attack");
                                System.out.println("You do a decent amount of damage");
                                FinalBoss.setDamage(Math.round(Math.random() * 25));
                                System.out.println("Now, " + FinalBoss.getName() + " of Varadel goes for his second attack and does " + FinalBoss.getDamage() + " damage");
                                MainCharacter.setHealth(MainCharacter.getHealth() - FinalBoss.getDamage());
                                if(MainCharacter.getHealth() <= 0){
                                    System.out.println("You died to the " + FinalBoss.getName() + " of Varadel's attack");
                                    System.out.println("Game over");
                                    System.exit(1);
                                }
                                System.out.println("You survived that hit and you go in for your second attack");
                                System.out.println("You do a great amount of damage");
                                FinalBoss.setDamage(Math.round(Math.random() * 30));
                                System.out.println("Now, " + FinalBoss.getName() + " of Varadel goes for his third attack and does " + FinalBoss.getDamage() + " damage");
                                MainCharacter.setHealth(MainCharacter.getHealth() - FinalBoss.getDamage());
                                if(MainCharacter.getHealth() <= 0){
                                    System.out.println("You died to the " + FinalBoss.getName() + " of Varadel's attack");
                                    System.out.println("Game over");
                                    System.exit(1);
                                }
                                System.out.println("You survived that hit and you go in for your third attack");
                                System.out.println("CRITICAL HIT!");
                                System.out.println("You do a insane amount of damage and defeat the " + FinalBoss.getName() + " of Varadel");
                                System.out.println("Congradulations in completing your journey");
                                System.exit(1);
                            }
                            MainCharacter.setHealth(maxHealth);
                            dayCounter = dayCounter + 1;
                            gameCounter = 1;
                        }else if(userInput.equals("5")){ //Prints the creatures you encountered the night before
                            if (dayCounter == 1){
                                System.out.println("This is your first day, so there couldn't be any creatures last night" + "\n");
                            }else if (monsters.size() == 0){
                                System.out.println("There were no creatures from the night before" + "\n");
                            }else{
                                System.out.println("Here are the creatures you encountered from the night before");
                                for(int i = 0; i < monsters.size(); i++){
                                    System.out.println("Monster " + (i + 1) + ":");
                                    System.out.println(monsters.get(i));
                                }
                                System.out.println("\n");
                            }
                        }else if(userInput.equals("6")){ // Saves your current game progress
                            saveCounter = 0;
                            while (saveCounter < 1){
                                System.out.println("Saving progress to GameSave.txt");
                                try{
                                    out = new FileWriter(inputFileObj);
                                    out.write(dayCounter + "\n");
                                    out.write(monthLength + "\n");
                                    out.write(Double.toString(maxHealth) + "\n");
                                    monsterCounter = monsters.size();
                                    out.write(monsterCounter + "\n");
                                    for(int i = 0; i < monsterNames.size(); i++){
                                        out.write(monsterNames.get(i) + "\n");
                                    }
                                    out.write(MainCharacter.toString() + "\n");
                                    if(monsters.size() > 0){
                                        for(int i = 0; i < monsters.size(); i++){
                                            out.write(monsters.get(i).toString()+ "\n");
                                        }
                                    }
                                    out.write(FinalBoss.toString()+ "\n");
                                    System.out.println("File saved");
                                    saveCounter = 1;
                                    out.close();
                                }catch (IOException e){
                                    System.out.println("Error: IOException");
                                }
                            }
                        }else if(userInput.equals("7")){ //quits the current game
                            quitCounter = 0;
                            while(quitCounter < 1){
                                System.out.println("Did you save the game:");
                                System.out.println("1)Yes");
                                System.out.println("2)No");
                                userInput = stdinScanner.nextLine();
                                if(userInput.equals("1")){
                                    quitCounter = 1;
                                    gameCounter = 1;
                                    monsterNames.clear();
                                    dayCounter = 40;
                                }else if (userInput.equals("2")){
                                    quitCounter = 1;
                                }else{
                                    System.out.println("Sorry, " + userInput + " is not a valid input");
                                }
                            }
                        }else{
                           System.out.println("Sorry " + userInput + " is not an option" + "\n");
                        }
                    }
                }
            } else if (userInput.equals("2")){ //opens the save file
                if(out == null){
                    System.out.println("There are no save files:" + "\n");
                }else{
                    System.out.println("loading GameSave.txt");
                    try{
                        reader = new BufferedReader(new FileReader(inputFileObj));
                        dayCounter = Integer.parseInt(reader.readLine());
                        monthLength = Integer.parseInt(reader.readLine());
                        maxHealth = Double.parseDouble(reader.readLine());
                        monsterCounter = Integer.parseInt(reader.readLine());
                        for(int i = 0; i < 4; i++){
                            monsterNames.add(reader.readLine());
                        }
                        playerName = reader.readLine();
                        maxHealth = Double.parseDouble(reader.readLine());
                        if(monsterCounter == 1){
                            Monster Monster1 = new Monster();
                            Monster1.setName(reader.readLine());
                            Monster1.setDamage(Double.parseDouble(reader.readLine()));
                            monsters.add(Monster1);
                        }else if(monsterCounter == 2){
                            Monster Monster1 = new Monster();
                            Monster1.setName(reader.readLine());
                            Monster1.setDamage(Double.parseDouble(reader.readLine()));
                            monsters.add(Monster1);
                            Monster Monster2 = new Monster();
                            Monster2.setName(reader.readLine());
                            Monster2.setDamage(Double.parseDouble(reader.readLine()));
                            monsters.add(Monster2);
                        }
                        bossName = reader.readLine();
                        System.out.println("Day counter: " + dayCounter);
                        System.out.println("Month length: " + monthLength);
                        System.out.println("Save successfully loaded");
                        System.out.println("Enter 1 at the start menu to start playing your save" + "\n");
                        reader.close();
                    }catch (IOException e){
                        System.out.println("Error: IOException");
                    }
                }
            } else if (userInput.equals("3")){ //Ends the game
                System.out.println("Thank you");
                mainCounter = mainCounter + 1;
            } else {
                System.out.println("Sorry, " + userInput + " is not an option" + "\n");
            }
        }
    }
}