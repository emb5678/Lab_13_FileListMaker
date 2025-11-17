import java.util.Scanner;
import java.util.ArrayList;
import java.io.*;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

//I am using a modified version of my lab 11 code for this, so some of my code will match.
public class Main {
    public static boolean needsSaved = false;
    public static String fileName = "output";
    public static ArrayList<String> list = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);
    public static String filePath = System.getProperty("user.dir") + "/src/" + fileName + ".txt";
    public static void main(String[] args) {
       boolean anotherLine = false;

       while (!anotherLine) {
           System.out.println("A: Add");
           System.out.println("D: Delete");
           System.out.println("I: Insert an item into the list");
           System.out.println("V: View the list");
           System.out.println("M: Move the item");
           System.out.println("O: Open an item from the list");
           System.out.println("S: Save the current list to the disk");
           System.out.println("C: Clear the elements from the list");
           System.out.println("Q: Quit the program");
           String userModification = SafeInput.getRegExString(scanner, "What do you want to do?", "[AaDdIiVvMmOoSsCcQq]");

           switch (userModification) {
               case "A": case "a":
                    String userAddition = SafeInput.getNonZeroLenLength(scanner, "What would you like to add to the list");
                    list.add(userAddition);
                    needsSaved = true;
                    checkSave();
                    break;
                    case "D": case "d":
                        if(list.isEmpty()) {
                            System.out.println("There is nothing inside of the list.");
                            break;
                        }
                        System.out.println(list);
                        int delIndex = SafeInput.getRangedInt(scanner, "What line would you like to remove from the list?", 1, list.size());
                        list.remove(delIndex);
                        System.out.println("Line " +  delIndex + " was removed from the list.");
                        needsSaved = true;
                        checkSave();
                        break;

               case "I": case "i":
                   if(list.isEmpty()) {
                       String insertItem = SafeInput.getNonZeroLenLength(scanner, "What would you like to add to the list");
                       System.out.println("There is nothing inside of the list, I'm going to insert this at the top of the list.");
                       list.add(insertItem);
                       System.out.println(insertItem + " was added to the top of the list.");
                       needsSaved = true;
                       break;
                   }
                   System.out.println(list);
                   int insertIndex = SafeInput.getRangedInt(scanner, "Where would you like to insert the line to?", 1, list.size());
                   String newItem = SafeInput.getNonZeroLenLength(scanner, "What do you want to add to the list?");
                   list.add(insertIndex - 1, newItem);
                   System.out.println(insertIndex + " was inserted to the list");
                   needsSaved = true;
                   checkSave();
                   break;

                   case "V": case "v":
                       if (list.isEmpty()) {
                           System.out.println("There is nothing inside of the list for you to see.");
                           break;
                       }
                       System.out.println(list);
                       break;

                       case "M": case "m":
                           if (list.isEmpty()) {
                               System.out.println("There is nothing to be moved.");
                               break;
                           }

                           System.out.println("\nCurrent List");
                           for (int i = 0; i < list.size(); i++) {
                               System.out.printf("%d: %s%n", i + 1, list.get(i));
                           }

                           int fromIndex = SafeInput.getRangedInt(scanner, "Where do you want to move the line from?", 1, list.size()) - 1;
                           int toIndex = SafeInput.getRangedInt(scanner, "Where do you want to move the line to?", 1, list.size()) - 1;

                           String item = list.remove(fromIndex);
                           list.add(toIndex, item);
                           System.out.println("Moved " + item + " from " + fromIndex + " to " + toIndex + ".");
                           needsSaved = true;
                           checkSave();
                           break;
               case "O": case "o":

                   if (needsSaved) {
                       boolean askSave = SafeInput.getYNConfirm(scanner, "You have unsaved changes. Do you want to save them?");
                       if (askSave) {
                           saveListToFile();
                       } else {
                           System.out.println("Did not save the changes to the file.");
                       }
                   }

                   String userFile = SafeInput.getNonZeroLenLength(scanner, "What is the name of the file that you want to open?");

                   try {
                       File file = new File("src/" + userFile + ".txt");
                       Scanner fileScanner = new Scanner(file);
                       list.clear();
                    while (fileScanner.hasNextLine()) {
                        list.add(fileScanner.nextLine());
                    }

                    fileScanner.close();
                    needsSaved = false;
                    System.out.println("List loaded successfully from " + userFile);
                   }catch(FileNotFoundException e) {
                       System.out.println("The file " + userFile + " was not found.");
                   }
                   break;

               case "S": case "s":
                   String userFileNameChoice = SafeInput.getNonZeroLenLength(scanner, "What do you want the file to be named as?");
                   try {
                    FileWriter fileWriter = new FileWriter("src/" + userFileNameChoice + ".txt");
                    for (String line : list) {
                        fileWriter.write(line + "\n");
                    }
                    fileWriter.close();
                    needsSaved = false;
                    System.out.println("File " + userFileNameChoice + " was named as " + userFileNameChoice + ".txt");
                   } catch (IOException e) {
                       throw new RuntimeException(e);
                   }
                   break;
               case "Q": case "q":

                   if (needsSaved) {
                       boolean saveCheck = SafeInput.getYNConfirm(scanner, "You have unsaved changes, would you like to change them?");
                       if (saveCheck) {
                           saveListToFile();
                       } else {
                           System.out.println("Did not save the changes to the file.");
                       }
                   }

                    boolean askQuit = SafeInput.getYNConfirm(scanner, "Are you sure that you want to quit the program?");
                    if (askQuit) {
                        boolean confirmQuit = SafeInput.getYNConfirm(scanner, "Are you sure that you want to quit?");
                        if (confirmQuit) {
                            try{
                                Thread.sleep(2000);
                                System.out.println("Ok, exiting the program.");
                                Thread.sleep(2000);
                                System.exit(0);
                            }catch(Exception e){
                                System.out.println("Could not execute the operation");
                            }
                        }
                    }
                    break;
               default:
                   System.out.println("Invalid input.");
                   break;
           }

           boolean checkAdd = SafeInput.getYNConfirm(scanner, "Is there anything else that you want to add to the list?");

           anotherLine = !checkAdd;
       }
   }

   public static void saveListToFile() {
        String userFileName = SafeInput.getNonZeroLenLength(scanner,"What would you like to name the file?");
       try {
           FileWriter fileWriter = new FileWriter("src/" + userFileName + ".txt");
           for (String line : list) {
               fileWriter.write(line + "\n");
           }
           fileWriter.close();
           needsSaved = false;
           System.out.println("The file was successfully saved as " + userFileName + ".txt");
       } catch (IOException e) {
           throw new RuntimeException(e);
       }
   }

   public static void checkSave() {
        if(needsSaved) {
            boolean userChoice = SafeInput.getYNConfirm(scanner, "Do you want to save the file?");
            if (userChoice) {
                saveListToFile();
            } else {
                try {
                    Thread.sleep(1000);
                    boolean userConfirm = SafeInput.getYNConfirm(scanner, "Are you sure that you don't want to save the file?");
                    if(userConfirm) {
                        saveListToFile();
                    } else {
                        System.out.println("Your changes were not saved.");
                    }
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        }
   }
}