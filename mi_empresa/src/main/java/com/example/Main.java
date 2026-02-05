package com.example;

public class Main {

    public static void main(String[] args) {
        EmpleadoController ec = new EmpleadoController();

        /* ec.addEmpleado(new Empleado("Juan", 10, 1000, "10/10/1999"));
        ec.addEmpleado(new Empleado("Alicia", 10, 1400, "07/08/2000", "Profesora"));
        ec.addEmpleado(new Empleado("María Jesús", 20, 1500, "05/01/2005", "Analista", 100));
        ec.addEmpleado(new Empleado("Alberto", 20, 1100, "15/11/2001"));
        ec.addEmpleado(new Empleado("Fernando", 30, 1400, "20/11/1999", "Analista", 200)); */

        // Visualiza los empleados del departamento 10.
        // ec.verEmpleadoDepto(10);

        // Visualiza los empleados del departamento 10 y 20.
        // ec.verEmpleados2Deptos(10, 20);

        // Obtén los empleados con salario > 1300 y oficio Profesora.
        // ec.verEmpleadosSalarioOficio(1300, "Profesora");

        // Sube el salario de los analistas en 100€, a todos los analistas.
        // ec.actualizarSalarioPorOficio(100, "Analista");

        // Decrementa la comisión existente en 20€.
        // ec.decrementoComision(20);

        // Visualiza la media de salario.
        // ec.mediaSalario();

        // Visualiza por departamento el número de empleados, el salario medio y el máximo salario.
        // ec.verDeptos();

        // Visualiza el nombre del empleado que tiene el máximo salario.
        ec.salarioMax();
    }
}