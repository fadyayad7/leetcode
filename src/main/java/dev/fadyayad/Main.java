package dev.fadyayad;
//
//Amazon Transaction Logs Exercise
//Problem Statement:
//You need to identify users performing an excessive number of transactions that might indicate service abuse.
//Task:
//Given a log file of transactions and a threshold, find all users who have a number of transactions exceeding the threshold, and return their user IDs in ascending numeric order.
//Input Format:
//
//logs: A string array where each entry contains space-separated values:
//
//sender_user_id: 1-9 digits
//recipient_user_id: 1-9 digits
//amount_of_transaction: 1-9 digits
//
//
//threshold: An integer representing the maximum acceptable number of transactions
//
//Example:
//logs = ["88 99 200", "88 99 300", "99 32 100", " 12 12 15"]
//threshold = 2
//Expected Output:
//Users with more than 2 transactions (user 88 has 2, user 99 has 2, user 32 has 1, user 12 has 1) - so no users exceed the threshold in this case, or you'd return a list of user IDs in ascending order if any did.

import org.junit.Assert;

import java.util.*;

public class Main {

    public static List<String> transactionLogs(String[] logs, int threshold) {

        List<String> result = new ArrayList<>();
        Map<String, Integer> transactionsCount = new HashMap<>();
        String[] splitted;
        for (int i=0; i<logs.length; i++){
            splitted = logs[i].split(" ");
            transactionsCount.putIfAbsent(splitted[0], 0);
            transactionsCount.putIfAbsent(splitted[1], 0);
            transactionsCount.put(splitted[0], transactionsCount.get(splitted[0]) + 1);
            transactionsCount.put(splitted[1], transactionsCount.get(splitted[1]) + 1);
        }

        transactionsCount.entrySet().stream()
                .filter(entry -> entry.getValue() >= threshold)
                .map(Map.Entry::getKey)
                .forEach(result::add);

        return result;

        //logs = ["88 99 200", "88 99 300", "99 32 100", " 12 12 15"]
        //
    }

    public static void main(String[] args) {
        Assert.assertTrue(new HashSet<>(transactionLogs(new String[]{"88 99 200", "88 99 300", "99 32 100", " 12 12 15"}, 2)).containsAll(
                List.of("88", "99")
        ));
        Assert.assertTrue(new HashSet<>(transactionLogs(new String[]{"1 2 50", "1 7 70", "1 3 20", "2 2 17"}, 2)).containsAll(
                List.of("1", "2")
        ));
        Assert.assertTrue(new HashSet<>(transactionLogs(new String[]{"9 7 50", "22 7 20", "33 7 50", "22 7 30"}, 3)).containsAll(
                List.of("7")
        ));
    }
}