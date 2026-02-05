package com.example;

import java.util.ArrayList;
import java.util.List;

import org.bson.Document;
import org.bson.conversions.Bson;

import com.mongodb.client.model.*;
import com.mongodb.client.result.UpdateResult;
import com.mongodb.internal.operation.AggregateToCollectionOperation;

public class EmpleadoController {

    public void addEmpleado(Empleado emp){

        try (MongoProvider mp = new MongoProvider()) {

            mp.empleados().insertOne(new Document()
                .append("nombre", emp.getNombre())
                .append("depto", emp.getDepartamento())
                .append("salario", emp.getSalario())
                .append("fechaalta", emp.getFechaAlta())
                .append("oficio", emp.getOficio())
                .append("comision", emp.getComision())
            );

            System.out.println("Empleado creado.");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    public void verEmpleadoDepto(int dep){

        ArrayList<Document> docs = new ArrayList<>();
        
        try (MongoProvider mp = new MongoProvider()) {

            Bson filtro = Filters.eq("depto", dep);
            mp.empleados().find(filtro).into(docs);

            for (Document doc : docs) {
                System.out.println(doc);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    
    }

    public void verEmpleados2Deptos(int dep1, int dep2){

        ArrayList<Document> docs = new ArrayList<>();
        
        try (MongoProvider mp = new MongoProvider()) {

            Bson filtro = Filters.or(Filters.eq("depto", dep1), Filters.eq("depto", dep2));
            mp.empleados().find(filtro).into(docs);

            for (Document doc : docs) {
                System.out.println(doc);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    
    }

    public void verEmpleadosSalarioOficio(int salario, String oficio){

        ArrayList<Document> docs = new ArrayList<>();
        
        try (MongoProvider mp = new MongoProvider()) {
            
            Bson filtro = Filters.and(Filters.gt("salario", salario), Filters.eq("oficio", oficio));
            mp.empleados().find(filtro).into(docs);
            
            for (Document doc : docs) {
                System.out.println(doc);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    
    }

    public void actualizarSalarioPorOficio(int cambioSalarial, String oficio){
        
        try (MongoProvider mp = new MongoProvider()) {

            Bson filter = Filters.eq("oficio", oficio);
            Bson update = Updates.inc("salario", cambioSalarial);
            UpdateResult ur = mp.empleados().updateMany(filter, update);
            System.out.println(ur);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    
    }

    public void decrementoComision(int cambioComision){
        
        try (MongoProvider mp = new MongoProvider()) {

            Bson filter = Filters.gte("comision", cambioComision);
            Bson update = Updates.inc("comision", cambioComision*(-1));
            UpdateResult ur = mp.empleados().updateMany(filter, update);
            System.out.println(ur);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    
    }

    public void mediaSalario(){

        ArrayList<Document> docs = new ArrayList<>();
        int suma = 0;
        int total = 0;
        
        try (MongoProvider mp = new MongoProvider()) {

            Bson proj = Projections.fields(Projections.include("salario"), Projections.exclude("_id"));
            mp.empleados().find().projection(proj).into(docs);

            for (Document doc : docs) {
                suma += (int) doc.get("salario");
                total++;
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    
        System.out.println(suma / total);
    }

    public void verDeptos(){

        /* ArrayList<Document> docs = new ArrayList<>();
        int suma = 0;
        int total = 0;

        try (MongoProvider mp = new MongoProvider()) {
            
            mp.empleados().find(Filters.eq("depto", 10)).sort(Sorts.descending("salario")).into(docs);

            for (Document doc : docs) {
                suma += (int) doc.get("salario");
                total++;
            }

            System.out.println("\nDepto. 10\nEmpleados: " + docs.size() 
                                + "\nSalario medio: " + (suma/total)
                                + "€\nSalario máximo: " + docs.get(0).get("salario") + "€");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        } */

        List<Document> lista = new ArrayList<>();
        List<Bson> pipeline = List.of(
            Aggregates.group("$depto",
                Accumulators.sum("numEmpleados", 1),
                Accumulators.avg("salarioMedio", "$salario"),  
                Accumulators.max("numEmpleados", "$salario")
            ),
            Aggregates.sort(Sorts.ascending("depto"))
        );

        try (MongoProvider mp = new MongoProvider()) {
            mp.empleados().aggregate(pipeline).into(lista);
            System.out.println(lista);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    public void salarioMax(){

        try (MongoProvider mp = new MongoProvider()) {

            Document doc = mp.empleados().find().sort(Sorts.descending("salario")).first();

            System.out.println("\nEmpleado con el salario máximo: " + doc.get("nombre")
                                + "\nSalario: " + doc.get("salario") + "€");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}