package com;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.server.enums.Operation;
import com.server.network.Request;
import com.server.network.Response;
import com.server.network.ServerClient;
import java.util.Scanner;

public class Main {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    static void main() {
        try {
            ServerClient client = ServerClient.getInstance();
            if (client == null) {
                System.err.println("Не удалось подключиться к серверу. Убедитесь, что сервер запущен.");
                return;
            }
            Scanner scanner = new Scanner(System.in);
            while (true) {
                System.out.println("Система управления ипотечными кредитами:");
                System.out.println("1. Добавить ипотечный кредит");
                System.out.println("2. Вывести все ипотечные кредиты");
                System.out.println("3. Изменить ипотечный кредит");
                System.out.println("4. Удалить ипотечный кредит");
                System.out.println("0. Выход");
                String choice = scanner.nextLine();
                switch (choice) {
                    case "1":{
                        System.out.println("Введите сумму кредита:");
                        String amount = scanner.nextLine();
                        System.out.println("Введите срок (в месяцах):");
                        String termMonths = scanner.nextLine();
                        System.out.println("Введите ставку (в процентах):");
                        String interestRate = scanner.nextLine();
                        System.out.println("Введите дату выдачи (YYYY-MM-DD):");
                        String issueDate = scanner.nextLine();
                        String payload = "{\"amount\":" + amount +
                                ",\"termMonths\":" + termMonths +
                                ",\"interestRate\":" + interestRate +
                                ",\"issueDate\":\"" + issueDate + "\"}";
                        Response resp = client.sendRequest(new Request(Operation.CREATE_MORTGAGE, payload));
                        printResponse(resp);
                        break;
                    }
                    case "2": {
                        Response resp = client.sendRequest(new Request(Operation.GET_ALL_MORTGAGES, null));
                        printResponse(resp);
                        break;
                    }
                    case "3":{
                        System.out.println("Введите ID ипотечного кредита:");
                        String id = scanner.nextLine();
                        System.out.println("Введите сумму кредита:");
                        String amount = scanner.nextLine();
                        System.out.println("Введите срок (в месяцах):");
                        String termMonths = scanner.nextLine();
                        System.out.println("Введите ставку (в процентах):");
                        String interestRate = scanner.nextLine();
                        System.out.println("Введите дату выдачи (YYYY-MM-DD):");
                        String issueDate = scanner.nextLine();
                        String payload = "{\"id\":" + id +
                                ",\"amount\":" + amount +
                                ",\"termMonths\":" + termMonths +
                                ",\"interestRate\":" + interestRate +
                                ",\"issueDate\":\"" + issueDate + "\"}";
                        Response resp = client.sendRequest(new Request(Operation.UPDATE_MORTGAGE, payload));
                        printResponse(resp);
                        break;
                    }
                    case "4":{
                        Response resp = client.sendRequest(new Request(Operation.GET_ALL_MORTGAGES, null));
                        printResponse(resp);
                        System.out.println("Введите ID удаляемого ипотечного кредита:");
                        String deleteChoice = scanner.nextLine();
                        Response deleteResponse = client.sendRequest(new Request(Operation.DELETE_MORTGAGE, deleteChoice));
                        printResponse(deleteResponse);
                        break;
                    }
                    case "0":
                        client.sendRequest(new Request(Operation.DISCONNECT, null));
                        client.disconnect();
                        System.out.println("\nДемонстрация завершена.");
                        return;

                    default:
                        System.out.println("Неизвестная команда. Повторите ввод.");
                }
            }
        } catch (Exception e) {
            System.out.println("Возникла ошибка" + e.getMessage());
        }
    }

    private static void printResponse(Response resp) {
        if (resp == null) {
            System.out.println("Нет ответа от сервера");
            System.out.println();
            return;
        }

        if (!resp.isSuccess()) {
            System.out.println("Ошибка: " + resp.getMessage());
            System.out.println();
            return;
        }

        String data = resp.getData();
        if (data == null || data.isBlank() || "null".equalsIgnoreCase(data.trim())) {
            System.out.println(resp.getMessage());
            System.out.println();
            return;
        }

        try {
            JsonNode root = MAPPER.readTree(data);
            if (root.isArray()) {
                printTableHeader();
                for (JsonNode node : root) {
                    printMortgageRow(node);
                }
            } else if (root.isObject()) {
                printTableHeader();
                printMortgageRow(root);
            } else {
                System.out.println(data);
            }
        } catch (Exception e) {
            System.out.println(data);
        }
        System.out.println();
    }

    private static void printTableHeader() {
        System.out.printf("%-4s | %-14s | %-14s | %-12s | %-12s%n",
                "ID", "Сумма", "Срок(мес.)", "Ставка(%)", "Дата выдачи");
        System.out.println("---------------------------------------------------------------------");
    }

    private static void printMortgageRow(JsonNode node) {
        String id = node.path("id").isMissingNode() ? "-" : node.path("id").asText("-");
        String amount = node.path("amount").isMissingNode() ? "-" : node.path("amount").asText("-");
        String termMonths = node.path("termMonths").isMissingNode() ? "-" : node.path("termMonths").asText("-");
        String interestRate = node.path("interestRate").isMissingNode() ? "-" : node.path("interestRate").asText("-");
        String issueDate = node.path("issueDate").isMissingNode() ? "-" : node.path("issueDate").asText("-");

        System.out.printf("%-4s | %-14s | %-14s | %-12s | %-12s%n",
                id, amount, termMonths, interestRate, issueDate);
    }
}
