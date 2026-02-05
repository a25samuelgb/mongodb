package com.example;

import java.util.ArrayList;
import org.bson.Document;
import com.mongodb.client.model.Filters;

public class Main {
    public static void main(String[] args) {
        // addAlumno("nombre", edad, "ciclo");
        // findAlumno();
        // borrarPorNombre("nombre");
    }

    public static void addAlumno(String nombre, int edad, String ciclo){
        try (MongoProvider mp = new MongoProvider()) {

            mp.alumnado().insertOne(new Document()
                .append("nombre", nombre)
                .append("edad", edad)
                .append("ciclo", ciclo));

            System.out.println("Alumno creado.");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void findAlumno(){
        try (MongoProvider mp = new MongoProvider()) {

            ArrayList<Document> docs = new ArrayList<>();

            mp.alumnado().find().into(docs);

            for (Document doc : docs) {
                System.out.println(doc);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static long borrarPorNombre(String nombre){
        long resultado = 0;

        try (MongoProvider mp = new MongoProvider()) {

            resultado = mp.alumnado().deleteOne(Filters.eq("nombre", nombre)).getDeletedCount();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return resultado;
    }
}