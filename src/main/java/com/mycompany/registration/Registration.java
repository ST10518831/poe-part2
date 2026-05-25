/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registration;

/**
 *
 * @author Phumelele
 */
import java.util.Scanner;

public class Registration {

    public static void main(String[] args) {

        Login login = new Login();
        Scanner scanner = new Scanner(System.in);
        Message message = new Message();

        System.out.println("________Register________");
        System.out.print("Enter your first name: ");
        login.firstName = scanner.next();

        System.out.print("Enter your last name: ");
        login.lastName = scanner.next();

        System.out.print("Enter Username: ");
        login.userName = scanner.next();

        System.out.print("Enter password: ");
        login.password = scanner.next();

        System.out.print("Enter cellphone number: ");
        login.cellPhone = scanner.next();

        System.out.println(login.registerUser());

        while (!login.checkUserName() || !login.checkPasswordComplexity()) {

            System.out.println("Try to register again!!!!!");

            System.out.print("Enter Username: ");
            login.userName = scanner.next();

            System.out.print("Enter Password: ");
            login.password = scanner.next();

            System.out.print("Enter cellphone number: ");
            login.cellPhone = scanner.next();

            System.out.println(login.registerUser());
        }

        System.out.println("________Login________");

        System.out.print("Enter Username: ");
        login.enteredUser = scanner.next();

        System.out.print("Enter Password: ");
        login.enteredPass = scanner.next();

        System.out.print("Enter cellphone number: ");
        login.enteredCell = scanner.next();

        System.out.println(login.returnLoginStatus());

        while (!login.loginUser()) {

            System.out.println("Try to Login again ..........");

            System.out.print("Enter Username: ");
            login.enteredUser = scanner.next();

            System.out.print("Enter Password: ");
            login.enteredPass = scanner.next();

            System.out.println("Enter cellphone number: ");
            login.enteredCell = scanner.next();

            System.out.println(login.returnLoginStatus());
        }

        System.out.println("Welcome to QuickChat.");

        do {

            System.out.println("\n________Menu________");
            System.out.println("1) Send Message");
            System.out.println("2) Show Recently Sent Messages");
            System.out.println("3) Quit");
            System.out.print("Choose an option: ");

            message.choice = scanner.nextInt();

            switch (message.choice) {

                case 1:

                    
                    System.out.print("How many messages would you like to send?: ");
                    int totalMessages = scanner.nextInt();

                    scanner.nextLine();

                    
                    for (int i = 0; i < totalMessages; i++) {

                        System.out.println("\n________Message " + (i + 1) + "________");

                        System.out.print("Enter recipient number(include (+) country code): ");
                        message.recipient = scanner.next();

                        while (!message.checkRecipientCell()
                                .equals("Cellphone number successfully captured.")) {

                            System.out.print(
                                    "Re-enter recipient number(include (+) country code): ");

                            message.recipient = scanner.next();
                        }

                        scanner.nextLine();

                        System.out.print("Type message.....(max 250 characters): ");
                        message.message = scanner.nextLine();

                        while (message.message.length() > 250) {

                            System.out.println("Message too long.");

                            System.out.print("Type message.....(max 250 characters): ");
                            message.message = scanner.nextLine();
                        }

                        
                        message.messageID =
                                String.valueOf(
                                        (long) (Math.random() * 1000000000L));

                        if (message.checkMessageID()) {

                            System.out.println("Message ID successfully created.");

                        } else {

                            System.out.println("Message ID creation failed.");
                        }

                        
                        message.messagesSent++;

                        
                        message.createMessageHash();

                        System.out.println("""
                                1. Send Message
                                2. Store Message
                                3. Disregard
                                """);

                        String action = scanner.next();

                        switch (action) {

                            case "1":

                                System.out.println(message.sentMessage());

                                message.addMessage();

                                break;

                            case "2":

                                System.out.println("Message successfully stored.");

                                break;

                            case "3":

                                System.out.println("Message disregarded.");

                                break;

                            default:

                                System.out.println("Invalid option.");
                        }
                    }

                    break;

                case 2:

                    System.out.println("Coming soon.");

                    break;

                case 3:

                    System.out.println("Goodbye!");

                    break;

                default:

                    System.out.println("Invalid option.");
            }

        } while (message.choice != 3);
    }
}