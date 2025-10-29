public class Alumno {
    private String nombre;
    private String apellido;
    double nota1;
    double nota2;
    double nota3;

    public Alumno() {
    }

    public Alumno(String nombre, String apellido, double nota1, double nota2, double nota3) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.nota3 = nota3;
        this.nota2 = nota2;
        this.nota1 = nota1;

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getNota3() {
        return nota3;
    }

    public void setNota3(double nota3) {
        this.nota3 = nota3;
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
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

