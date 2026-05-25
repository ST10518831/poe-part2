/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.registration;

/**
 *
 * @author Phumelele
 */
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class MessageStorage {

    // Store all Message objects
    private ArrayList<Message> messages = new ArrayList<>();


    // Add message object
    public void addMessage(Message message) {

        messages.add(message);
    }


    // Save messages to JSON file
    public String saveMessagesToJson(String filename) {

        JSONArray array = new JSONArray();

        for (Message m : messages) {

            JSONObject obj = new JSONObject();

            obj.put("MessageID", m.messageID);
            obj.put("Recipient", m.recipient);
            obj.put("Message", m.message);
            obj.put("MessageHash", m.messageHash);
            obj.put("Status", m.status);

            array.put(obj);
        }

        try (FileWriter writer = new FileWriter(filename)) {

            writer.write(array.toString(4));

            return "Messages successfully stored in JSON file.";

        } catch (IOException e) {

            return "Error saving messages.";
        }
    }


    // Return total messages
    public int getTotalMessages() {

        return messages.size();
    }


    // Print all messages
    public String printMessages() {

        String allMessages = "";

        for (Message m : messages) {

            allMessages +=
                    "Message ID: " + m.messageID +
                    "\nMessage Hash: " + m.messageHash +
                    "\nRecipient: " + m.recipient +
                    "\nMessage: " + m.message +
                    "\nStatus: " + m.status +
                    "\n\n";
        }

        return allMessages;
    }
}