void main() {
    Alumno alumno = new Alumno("Julian ", "Chavez");
    Profesor p = new Profesor("Rafa", 2024);
    Curso cs = new Curso("JAVA", 1, alumno, p);

    System.out.println(cs);
}