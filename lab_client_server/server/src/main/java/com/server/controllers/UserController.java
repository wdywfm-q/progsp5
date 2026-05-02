package com.server.controllers;
import com.server.exceptions.ResponseException;
import com.server.model.entities.User;
import com.server.network.Request;
import com.server.network.Response;
import com.server.serializer.Deserializer;
import com.server.serializer.Serializer;
import com.server.services.UserService;

public class UserController {
    private final UserService userService = new UserService();

    public Response login(Request request) {
        try {
            User creds = Deserializer.deserialize(request.getData(), User.class);
            User user = userService.findByLogin(creds.getLogin());
            if (user != null && user.getPassword().equals(creds.getPassword())) {
                return new Response(true, "Login successful", Serializer.serialize(user));
            }
            return new Response(false, "Invalid login or password", null);
        } catch (Exception e) {
            throw new ResponseException(e.getMessage());
        }
    }

    public Response register(Request request) {
        try {
            User user = Deserializer.deserialize(request.getData(), User.class);
            if (userService.findByLogin(user.getLogin()) != null) {
                return new Response(false, "User already exists", null);
            }
            userService.create(user);
            return new Response(true, "User registered", Serializer.serialize(user));
        } catch (Exception e) {
            throw new ResponseException(e.getMessage());
        }
    }

    public Response getAllUsers() {
        try {
            return new Response(true, "Users list", Serializer.serialize(userService.readAll()));
        } catch (Exception e) {
            throw new ResponseException(e.getMessage());
        }
    }

    public Response deleteUser(Request request) {
        try {
            Long id = Long.parseLong(request.getData().trim());
            userService.delete(id);
            return new Response(true, "User deleted", null);
        } catch (Exception e) {
            throw new ResponseException(e.getMessage());
        }
    }

    public Response updateEntity(Request request) {
        try {
            User user = Deserializer.deserialize(request.getData(), User.class);
            userService.update(user);
            return new Response(true, "User updated", Serializer.serialize(user));
        } catch (Exception e) {
            throw new ResponseException(e.getMessage());
        }
    }

    public Response readEntity(Request request) {
        try {
            Long id = Long.parseLong(request.getData().trim());
            User user = userService.read(id);
            if (user == null) return new Response(false, "User not found", null);
            return new Response(true, "User found", Serializer.serialize(user));
        } catch (Exception e) {
            throw new ResponseException(e.getMessage());
        }
    }
}
