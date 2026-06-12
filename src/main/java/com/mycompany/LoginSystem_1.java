/*

 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import java.io.*;
import java.nio.file.*;
/**
 *
 * @author hp
 */
public class LoginSystem_1 {
    static Scanner input = new Scanner(System.in);
   

 

    // Check if username contains "_" and max 5 characters
    public static boolean checkUserName(String username) {
        return username.contains("_") && username.length()<= 5;
    }

    // Check if password has at least 8 chars, capital letter, number, special char
    public static boolean checkPasswordComplexity(String password) {
        String regex = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$";
        return Pattern.matches(regex, password);
    }

    // Check if cell phone number is valid (+27 followed by 9 digits)
    public static boolean checkCellPhoneNumber(String number) {
        String regex = "^\\+27\\d{9}$";
        return Pattern.matches(regex, number);
    }
   
   
    public static boolean checkMessageID(String MessageID){
         return MessageID.length()==10;
    }

   
    public static String checkRecipientCell(String cell){
        if (!checkCellPhoneNumber(cell)){
            return "Cell number is not correct. Must have 10 chars and it musit start with +27.";
        }
        return "Cell number is correct.";
    }
   
   
    // Register user and validate username and password
    public static String registerUser(String username, String password) {
        if (!checkUserName(username)) {
            return "Username is not correct. Must have _ and max 5 chars.";
        }
        if (!checkPasswordComplexity(password)) {
            return "Password is not correct. Must have 8+ chars, capital letter, number, and special char.";
        }
        return "Username and password successfully captured. User registered!";
    }
    public static boolean loginUser(String username, String password, String storedUsername, String storedPassword){
            return username.equals(storedUsername) && password.equals(storedPassword);
        }
   
    public static String returnLoginStatus(boolean status){
        if (status){
            return "Login successful! Welcome back!";
        }else{
            return "Username or password incorrect, please try again.";
        }
    }
    //Messaging
   
    public static String generateMessageID(){
        long id = (long) (Math.random() * 9000000000L) + 1000000000L;
        return String.valueOf(id);
    }

   
    public static String createMessageHash(String messageId, String message){
        String idPrefix = messageId.substring(0, 2);

    String[] words = message.trim().split("\\s+");
    int wordCount = words.length;
    String firstWord = words[0];
    String lastWord = words.length > 1 ? words[words.length - 1] : "";
   

    String hash = idPrefix + ":" + wordCount + ":" + firstWord + lastWord;
    return hash.toUpperCase();
    }
   
    public static String checkMessageLength(String message){
        if (message.length()> 250){
            int excess = message.length() - 250;
            return "Message exceeds 250 characters by " + excess +"; please reduce the size.";
        }
        return "Message ready to send.";
    }
   
    private static int totalMessageSent = 0;
    private static JSONArray storeMessage = new JSONArray();
    private static List<String[]> sentMessages = new ArrayList<>();
   
    //Parallel Array
    static ArrayList<String> sentMessagesList = new ArrayList<>();
    static ArrayList<String> disregardedMessages = new ArrayList<>();
    static ArrayList<String> storedMessagesList = new ArrayList<>();
    static ArrayList<String> messageHashList = new ArrayList<>();
    static ArrayList<String> messageIDList = new ArrayList<>();
    static ArrayList<String> senderList = new ArrayList<>();
    static ArrayList<String> recipientList = new ArrayList<>();
       
   
   
    public static int returnTotalMessages(){
        return totalMessageSent;
    }
   
   
   
    public static void sentMessage(String message, Scanner scanner, String messages, String senderCell){
     System.out.println("Please choose an option:");
    System.out.println("1. Send Message");
    System.out.println("2. Disregard Message");
    System.out.println("3. Store Message");
    System.out.print("Enter your choice (1-3): ");

    int choice;
    if (scanner.hasNextInt()){
        choice = scanner.nextInt();
        scanner.nextLine();
    }else{
        scanner.nextLine();
        System.out.println("Invalid choice.");
        return;
    }

    switch (choice) {
        case 1 -> {
            String msgId = generateMessageHashID();
            String hash = createMessageHash(msgId, message);
           
            System.out.print("Enter recipient cell (+27...):");
            String recipient = scanner.nextLine().trim();
           
            sentMessagesList.add(message);
            messageHashList.add(hash);
            messageIDList.add(msgId);
            senderList.add(senderCell);
            recipientList.add(recipient);
           
            sentMessages.add(new String[]{msgId, hash, recipient, message});
           
            sendMessage(message);
            System.out.println("Message ID :" + msgId);
            System.out.println("Message Hash:" + hash);
        }
           
        case 2 -> {
            disregardedMessages.add(messages);
            disregardMessage(scanner);
        }
       
        case 3 -> {
         String msgId = generateMessageID();
                String hash = createMessageHash(msgId, message);
 
                System.out.print("Enter recipient cell (+27...): ");
                String recipient = scanner.nextLine().trim();
 
                // Populate parallel arrays
                storedMessagesList.add(message);
                messageHashList.add(hash);
                messageIDList.add(msgId);
                senderList.add(senderCell);
                recipientList.add(recipient);
 
                storeMessage(msgId, message, recipient);
    }
    default -> System.out.println("Invalid choice. Please enter 1, 2, or 3.");
    }
}

private static void sendMessage(String message) {
    System.out.println("Message sent successfully");
    totalMessageSent++;
}

private static void disregardMessage(Scanner scanner) {
    System.out.println("Press 0 to disregard the message");
    if (scanner.hasNextInt()){
    int confirm = scanner.nextInt();
    scanner.nextLine();
    if (confirm == 0) {
        System.out.println("Message disregarded.");
    } else {
        System.out.println("Returning to menu...");
    }
    }else{
        scanner.nextLine();
    }
}

@SuppressWarnings("unchecked")
      public static void storeMessage(String messageId, String message, String recipient){
           JSONObject messageObject = new JSONObject();
    messageObject.put("messageId", messageId);
    messageObject.put("message", message);
    messageObject.put("recipient", recipient);
    messageObject.put("timestamp", java.time.LocalDateTime.now().toString());

    storeMessage.add(messageObject); // use put() not append()
     

    // Write to JSON file
    try (FileWriter file = new FileWriter("messages.json")) {
        file.write(storeMessage.toString()); // remove the (4) argument
        System.out.println("Message successfully stored");
    } catch (IOException e) {
        System.out.println("Error storing message: " + e.getMessage());
    }
}
   
    public static  String printMessages(){
        if (sentMessages.isEmpty()){
            return "No message sent yet.";          
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\n===== All Sent Message =====\n");
        for (String[] msg : sentMessages){
            sb.append("Message ID   :").append(msg[0]).append("\n");
            sb.append("Message Hash   :").append(msg[1]).append("\n");
            sb.append("Recipient   :").append(msg[2]).append("\n");
            sb.append("Message   :").append(msg[3]).append("\n");
            sb.append("-------------------\n");
        }
        return sb.toString();
    }
   
    public static void displayAllSendersAndRecipients() {
        if (storedMessagesList.isEmpty()) {
            System.out.println("No stored messages available.");
            return;
        }
        System.out.println("\n=== Senders and Recipients ===");
        for (int i = 0; i < storedMessagesList.size(); i++) {
            String sender = i < senderList.size() ? senderList.get(i) : "unknown";
            String recip  = i < recipientList.size() ? recipientList.get(i) : "unknown";
            System.out.println((i + 1) + ". From: " + sender + "  |  To: " + recip);
        }
    }
 
    // Feature b: Display the longest stored message
    public static void displayLongestMessage() {
        if (storedMessagesList.isEmpty()) {
            System.out.println("No stored messages available.");
            return;
        }
        int longestIndex = 0;
        for (int i = 1; i < storedMessagesList.size(); i++) {
            if (storedMessagesList.get(i).length() > storedMessagesList.get(longestIndex).length()) {
                longestIndex = i;
            }
        }
        System.out.println("\n=== Longest Stored Message ===");
        System.out.println("From    : " + (longestIndex < senderList.size() ? senderList.get(longestIndex) : "unknown"));
        System.out.println("To      : " + (longestIndex < recipientList.size() ? recipientList.get(longestIndex) : "unknown"));
        System.out.println("Message : " + storedMessagesList.get(longestIndex));
        System.out.println("Length  : " + storedMessagesList.get(longestIndex).length() + " chars");
    }
 
    // Feature c: Search by message ID
    public static void searchByMessageID(String searchID) {
        boolean found = false;
        for (int i = 0; i < messageIDList.size(); i++) {
            if (messageIDList.get(i).equals(searchID)) {
                System.out.println("\n=== Message Found ===");
                System.out.println("Recipient : " + (i < recipientList.size() ? recipientList.get(i) : "unknown"));
                System.out.println("Message   : " + (i < storedMessagesList.size() ? storedMessagesList.get(i)
                                                     : i < sentMessagesList.size() ? sentMessagesList.get(i) : "N/A"));
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("No message found with ID: " + searchID);
        }
    }
 
    // Feature d: Search all messages for a particular recipient
    public static void searchByRecipient(String searchRecipient) {
        boolean found = false;
        System.out.println("\n=== Messages for: " + searchRecipient + " ===");
        for (int i = 0; i < recipientList.size(); i++) {
            if (recipientList.get(i).equalsIgnoreCase(searchRecipient)) {
                System.out.println("From    : " + (i < senderList.size() ? senderList.get(i) : "unknown"));
                System.out.println("Message : " + (i < storedMessagesList.size() ? storedMessagesList.get(i)
                                                   : i < sentMessagesList.size() ? sentMessagesList.get(i) : "N/A"));
                System.out.println("Hash    : " + (i < messageHashList.size() ? messageHashList.get(i) : "N/A"));
                System.out.println("ID      : " + messageIDList.get(i));
                System.out.println("---");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No messages found for: " + searchRecipient);
        }
    }
 
    // Feature e: Delete a message using message hash
    public static boolean deleteByHash(String hash) {
        for (int i = 0; i < messageHashList.size(); i++) {
            if (messageHashList.get(i).equals(hash)) {
                System.out.println("Message deleted: \"" + (i < storedMessagesList.size()
                        ? storedMessagesList.get(i) : sentMessagesList.get(i)) + "\"");
                if (i < storedMessagesList.size()) storedMessagesList.remove(i);
                if (i < senderList.size()) senderList.remove(i);
                if (i < recipientList.size()) recipientList.remove(i);
                messageHashList.remove(i);
                messageIDList.remove(i);
                return true;
            }
        }
        System.out.println("No message found with hash: " + hash);
        return false;
    }
 
    // Feature f: Full message report
    public static void displayFullReport() {
        if (storedMessagesList.isEmpty()) {
            System.out.println("No stored messages to report.");
            return;
        }
        System.out.println("\n========== FULL MESSAGE REPORT ==========");
        System.out.println("Total stored messages: " + storedMessagesList.size());
        System.out.println("-----------------------------------------");
        for (int i = 0; i < storedMessagesList.size(); i++) {
            System.out.println("Message #" + (i + 1));
            System.out.println("  ID      : " + (i < messageIDList.size() ? messageIDList.get(i) : "N/A"));
            System.out.println("  Hash    : " + (i < messageHashList.size() ? messageHashList.get(i) : "N/A"));
            System.out.println("  From    : " + (i < senderList.size() ? senderList.get(i) : "unknown"));
            System.out.println("  To      : " + (i < recipientList.size() ? recipientList.get(i) : "unknown"));
            System.out.println("  Message : " + storedMessagesList.get(i));
            System.out.println("-----------------------------------------");
        }
    }
   
   
    public static void main(String[] args) {

        String storedUsername = "";
        String storedPassword = "";
        String cellPhone;

     
        // Loop until valid username
        String username;
        while (true) {
            System.out.print("Enter Username (must contain '_' and max 5 chars): ");
            username = input.nextLine();
            if (checkUserName(username)) break;
            System.out.println("Invalid username. Example: user_");
        }

        // Loop until valid password
        String password;
        while (true) {
            System.out.print("Enter Password (8+ chars, 1 capital, 1 number, 1 special char): ");
            password = input.nextLine();
            if (checkPasswordComplexity(password)) break;
            System.out.println("Invalid password. Example: Password1!");
        }

        // Register user
        String registerMessage = LoginSystem_1.registerUser(username, password);
        System.out.println(registerMessage);
        storedUsername = username;
        storedPassword = password;

        // Loop until valid cell phone
        while (true) {
            System.out.print("Enter Cell Phone (+27 followed by 9 digits): ");
            cellPhone = input.nextLine();
            if (checkCellPhoneNumber(cellPhone)) {
                System.out.println("Cell phone number successfully added.");
                break;
            }
            System.out.println("Invalid number. Must start with +27 and have 9 digits. Example: +27123456789");
        }

       
        System.out.println("\nLogin");

        String loginUser;
        String loginPass;
        boolean status;

        while (true) {
            System.out.print("Enter Username: ");
            loginUser = input.nextLine();

            System.out.print("Enter Password: ");
            loginPass = input.nextLine();

            status = LoginSystem_1.loginUser(loginUser, loginPass, storedUsername, storedPassword);

            System.out.println(LoginSystem_1.returnLoginStatus(status));

            if (status) break;// stop loop on successful login
        }
   
   
    System.out.println("\nWelcome to QuickChat. ");
   
    int numMessages = 0;
    while (true){
    System.out.print("How many messages do you wish to send? ");
    if (input.hasNextInt()){
        numMessages = input.nextInt();
        if (numMessages > 0){
            break;
        }
        }else{
        input.nextLine();
    }
    System.out.println("Please enter a valid number greater than 0.");
}
   
    int messageSentSoFar = 0;
   
    while (true){
        System.out.println("\n===== MENU =====");
        System.out.println("1. Send Message");
        System.out.println("2. Show Recently Sent Message");
        System.out.println("3. Quit");
        System.out.println("Choose an option: ");
       
        int menuChoice;
        if (input.hasNextInt()){
            menuChoice = input.nextInt();
            input.nextLine();
        }else{
            input.nextLine();
            System.out.println("Invalid choice. Please enter 1. 2. or 3.");
            continue;
        }
       
        switch (menuChoice){
            case 1 -> {
                if (messageSentSoFar >= numMessages){
                    System.out.println("You have reached your message limit of " + numMessages + ".");
                    break;
                }
               
                String message;
                while (true){
                    System.out.print("Enter your message (max 250 chars): ");
                    message = input.nextLine();
                    String lengthCheck = checkMessageLength(message);
                    if (lengthCheck.equals("Message ready to send." )){
                        System.out.println(lengthCheck);
                        break;
                    }
                    System.out.println(lengthCheck);
                     System.out.println("Please enter a message  of less than 250 characters");
                }
                sentMessage(message, input, message, cellPhone);
                messageSentSoFar++;
            }
            case 2 ->
                System.out.println("Coming Soon.");
            case 3 -> {
                System.out.println(printMessages());
                System.out.println("Total messages sent: " + returnTotalMessages());
                System.out.println("Goodbye!");
                return;
        }
           
            case 4 -> {
                    loadStoredMessagesFromFile();
 
                    boolean storedMenuRunning = true;
                    while (storedMenuRunning) {
                        System.out.println("\n=== Stored Messages ===");
                        System.out.println("a) Display sender and recipient of all stored messages");
                        System.out.println("b) Display the longest stored message");
                        System.out.println("c) Search for a message by ID");
                        System.out.println("d) Search messages for a specific recipient");
                        System.out.println("e) Delete a message using its hash");
                        System.out.println("f) Display full message report");
                        System.out.println("q) Back to main menu");
                        System.out.print("Choose: ");
                        String subChoice = input.nextLine().trim().toLowerCase();
 
                        switch (subChoice) {
                            case "a" -> displayAllSendersAndRecipients();
                            case "b" -> displayLongestMessage();
                            case "c" -> {
                                System.out.print("Enter Message ID: ");
                                String searchID = input.nextLine().trim();
                                searchByMessageID(searchID);
                            }
                            case "d" -> {
                                System.out.print("Enter recipient cell number: ");
                                String searchRecipient = input.nextLine().trim();
                                searchByRecipient(searchRecipient);
                            }
                            case "e" -> {
                                System.out.print("Enter message hash to delete: ");
                                String deleteHash = input.nextLine().trim();
                                deleteByHash(deleteHash);
                            }
                            case "f" -> displayFullReport();
                            case "q" -> storedMenuRunning = false;
                            default -> System.out.println("Invalid option. Please choose a-f or q.");
                        }
                    }
                }
 
                default -> System.out.println("Invalid choice. Please enter 1, 2, 3, or 4.");
            }
        }
    }

    private static String generateMessageHashID() {
    return generateMessageID();
}

    private static void loadStoredMessagesFromFile() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}