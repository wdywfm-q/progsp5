package com.server.network;
import com.server.controllers.*;
import com.server.enums.Operation;
import com.server.exceptions.ResponseException; 
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class ClientThread {
    private final Socket clientSocket;
    private final MortgageController mortgageController;
    private final UserController userController;
    private final RoleController roleController;

    public ClientThread(Socket socket) {
        this.clientSocket = socket;
        mortgageController = new MortgageController();
        userController = new UserController();
        roleController = new RoleController();
    }

    public void run() {
        try (
                ObjectInputStream input = new ObjectInputStream(clientSocket.getInputStream());
                ObjectOutputStream output = new ObjectOutputStream(clientSocket.getOutputStream())
        ) {
            boolean keepRunning = true;
            while (keepRunning) {
                try {
                    Request request = (Request) input.readObject();

                    if (request != null) {
                        Response response = processRequest(request);
                        if (request.getOperation() == Operation.DISCONNECT) {
                            keepRunning = false;
                        }
                        output.writeObject(response);
                        output.flush();
                    } else {
                        Response errorResponse = new Response(false, "Received invalid object", null);
                        output.writeObject(errorResponse);
                        output.flush();
                    }
                } catch (IOException e) {
                    System.err.println("Connection error: " + e.getMessage());
                    keepRunning = false;
                } catch (ClassNotFoundException e) {
                    System.err.println("Class not found: " + e.getMessage());
                    keepRunning = false;
                } catch (Exception e) {
                    e.printStackTrace();
                    keepRunning = false;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            closeConnection();
        }
    }

    private Response processRequest(Request request) {
        try {
            return switch (request.getOperation()) {
                case CREATE_MORTGAGE -> mortgageController.createMortgage(request);
                case READ_MORTGAGE_DATA -> mortgageController.getMortgageById(request);
                case UPDATE_MORTGAGE -> mortgageController.updateMortgage(request);
                case DELETE_MORTGAGE -> mortgageController.deleteMortgage(request);
                case READ_USER -> userController.readEntity(request);
                case DELETE_USER -> userController.deleteUser(request);
                case UPDATE_USER -> userController.updateEntity(request);
                case GET_ALL_USERS -> userController.getAllUsers();
                case GET_ALL_MORTGAGES -> mortgageController.getAllMortgages();
                case GET_ALL_ROLES -> roleController.getAllRoles();
                case LOGIN -> userController.login(request);
                case REGISTER -> userController.register(request);
                case DISCONNECT -> new Response(true, "Disconnected successfully", null);
                default -> new Response(false, "Received unknown operation", null);
            };
        } catch (ResponseException e) {
          return new Response(false, e.getMessage(), null);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response(false, "Something went wrong on the server side!", null);
        }
    }

    private void closeConnection() {
        try {
            clientSocket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
