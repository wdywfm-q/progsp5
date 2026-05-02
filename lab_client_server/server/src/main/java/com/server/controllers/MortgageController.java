package com.server.controllers;

import com.server.exceptions.ResponseException;
import com.server.model.entities.Mortgage;
import com.server.network.Request;
import com.server.network.Response;
import com.server.serializer.Deserializer;
import com.server.serializer.Serializer;
import com.server.services.MortgageService;

public class MortgageController {
    private final MortgageService mortgageService = new MortgageService();

    public Response createMortgage(Request request) {
        try {
            Mortgage mortgage = Deserializer.deserialize(request.getData(), Mortgage.class);
            mortgageService.create(mortgage);
            return new Response(true, "Mortgage created", Serializer.serialize(mortgage));
        } catch (Exception e) {
            throw new ResponseException(e.getMessage());
        }
    }

    public Response getAllMortgages() {
        try {
            return new Response(true, "Mortgages list", Serializer.serialize(mortgageService.readAll()));
        } catch (Exception e) {
            throw new ResponseException(e.getMessage());
        }
    }

    public Response getMortgageById(Request request) {
        try {
            Long id = Long.parseLong(request.getData().trim());
            Mortgage mortgage = mortgageService.read(id);
            if (mortgage == null) {
                return new Response(false, "Mortgage not found", null);
            }
            return new Response(true, "Mortgage found", Serializer.serialize(mortgage));
        } catch (Exception e) {
            throw new ResponseException(e.getMessage());
        }
    }

    public Response updateMortgage(Request request) {
        try {
            Mortgage mortgage = Deserializer.deserialize(request.getData(), Mortgage.class);
            mortgageService.update(mortgage);
            return new Response(true, "Mortgage updated", Serializer.serialize(mortgage));
        } catch (Exception e) {
            throw new ResponseException(e.getMessage());
        }
    }

    public Response deleteMortgage(Request request) {
        try {
            Long id = Long.parseLong(request.getData().trim());
            mortgageService.delete(id);
            return new Response(true, "Mortgage deleted", null);
        } catch (Exception e) {
            throw new ResponseException(e.getMessage());
        }
    }
}
