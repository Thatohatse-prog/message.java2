/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.message.java2;

/**
 *
 * @author nthat
 */
import java.util.Scanner;

public class QuickChat {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to QuickChat");

        System.out.print("Enter message: ");
        String message = input.nextLine();

        System.out.print("Enter recipient number (+27xxxxxxxxx): ");
        String recipient = input.nextLine();

        System.out.print("Enter number of messages sent: ");
        int num = input.nextInt();

        Message msg = new Message(message, recipient, num);

        System.out.println("\n--- Message Details ---");
        System.out.println(msg.checkMessageID());
        System.out.println(msg.checkRecipientCell());
        System.out.println(msg.checkMessageLength());
        System.out.println("Message Hash: " + msg.getMessageHash());

        System.out.println("\nChoose option:");
        System.out.println("1 - Send Message");
        System.out.println("2 - Delete Message");
        System.out.println("3 - Store Message");

        int choice = input.nextInt();

        System.out.println(msg.sentMessage(choice));
    }
}