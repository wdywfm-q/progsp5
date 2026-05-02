package com.server.controllers;
import com.server.exceptions.ResponseException;
import com.server.network.Response;
import com.server.serializer.Serializer;
import com.server.services.RoleService;

public class RoleController {
    private final RoleService roleService = new RoleService();

    public Response getAllRoles() {
        try {
            return new Response(true, "Roles list", Serializer.serialize(roleService.readAll()));
        } catch (Exception e) {
            throw new ResponseException(e.getMessage());
        }
    }
}
