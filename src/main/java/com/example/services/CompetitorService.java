package com.example.services;

import com.example.PersistenceManager;
import com.example.models.*;

import java.util.*;
import javax.annotation.PostConstruct;
import javax.persistence.*;
import javax.ws.rs.*;
import javax.ws.rs.core.*;

@Path("/competitors")
@Produces(MediaType.APPLICATION_JSON)
public class CompetitorService {

    EntityManager entityManager;

    @PostConstruct
    public void init() {
        entityManager = PersistenceManager.getInstance()
                .getEntityManagerFactory()
                .createEntityManager();
    }

    @GET
    public Response getAll() {

        Query q = entityManager.createQuery("SELECT c FROM Competitor c");
        List<Competitor> list = q.getResultList();

        return Response.status(200)
                .header("Access-Control-Allow-Origin", "*")
                .entity(list)
                .build();
    }

    @POST
    public Response createCompetitor(CompetitorDTO dto) {

        Competitor c = new Competitor();

        c.setId(UUID.randomUUID().toString()); // 🔥 IMPORTANTE

        c.setName(dto.getName());
        c.setSurname(dto.getSurname());
        c.setAge(dto.getAge());
        c.setCity(dto.getCity());
        c.setAddress(dto.getAddress());
        c.setTelephone(dto.getTelephone());
        c.setCellphone(dto.getCellphone());
        c.setCountry(dto.getCountry());

        c.setVehicle(dto.getVehicle());
        c.setProduct(dto.getProduct());

        try {
            entityManager.getTransaction().begin();
            entityManager.persist(c);
            entityManager.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }
        }

        return Response.status(200)
                .header("Access-Control-Allow-Origin", "*")
                .entity(c)
                .build();
    }

    @OPTIONS
    public Response cors() {
        return Response.status(200)
                .header("Access-Control-Allow-Origin", "*")
                .header("Access-Control-Allow-Methods", "GET, POST, OPTIONS")
                .header("Access-Control-Allow-Headers", "content-type")
                .build();
    }
}