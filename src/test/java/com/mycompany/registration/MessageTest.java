/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.registration;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {

    public MessageTest() {
    }

    @Test
    public void testCheckMessageID() {

        Message instance = new Message();

        instance.messageID = "1234567890";

        boolean result = instance.checkMessageID();

        assertTrue(result);
    }

    @Test
    public void testCheckRecipientCell() {

        Message instance = new Message();

        instance.recipient = "+27831234567";

        String result = instance.checkRecipientCell();

        assertEquals(
                "Cellphone number successfully captured.",
                result
        );
    }

    @Test
    public void testCreateMessageHash() {

        Message instance = new Message();

        instance.messageID = "00ABC";
        instance.messagesSent = 0;
        instance.message = "Hi tonight";

        String result = instance.createMessageHash();

        assertEquals(
                "00:0:HITONIGHT",
                result
        );
    }

    @Test
    public void testSentMessage() {

        Message instance = new Message();

        instance.message = "Hello";

        String result = instance.sentMessage();

        assertEquals(
                "Message successfully sent.",
                result
        );
    }

    @Test
    public void testAddMessage() {

        Message instance = new Message();

        instance.messageID = "12345";
        instance.messageHash = "12:0:HELLOWORLD";
        instance.recipient = "+27831234567";
        instance.message = "Hello World";
        instance.status = "Message successfully sent.";

        instance.addMessage();

        // FIXED FOR ARRAY
        assertEquals(1, instance.messageCount);
    }

    @Test
    public void testPrintMessages() {

        Message instance = new Message();

        instance.messageID = "12345";
        instance.messageHash = "12:0:HELLOWORLD";
        instance.recipient = "+27831234567";
        instance.message = "Hello World";
        instance.status = "Message successfully sent.";

        instance.addMessage();

        String result = instance.printMessages();

        assertNotNull(result);
        assertTrue(result.contains("Hello World"));
    }

    @Test
    public void testReturnTotalMessage() {

        Message instance = new Message();

        // FIXED FOR ARRAY VERSION
        instance.messageCount = 5;

        int result = instance.returnTotalMessage();

        assertEquals(5, result);
    }
}