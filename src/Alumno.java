public class Alumno {
    private String nombre;
    private String apellido;
    double nota1;
    double nota2;
    double nota3;

    public Alumno(String nombre,String apellido, double nota1, double nota2, double nota3) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.nota3 = nota3;
        this.nota2 = nota2;
        this.nota1 = nota1;

    }

    public Alumno(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }
    public double getMedia() {
        return (nota1 + nota2 + nota3)/3;
    }

    public boolean getAprobado(){
        boolean aprobado = getMedia() >=5;
        return aprobado;
    }

    public String toString(){
        return this.nombre + " " + this.apellido + " ha aprobado : " + getAprobado();
    }
}

