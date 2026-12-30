package EstudiosIndependientes;

public class EI7Materia {

    private String nombre;
    private int nrc;
    private String profesor;

    EI7Materia(String nombre, int nrc, String profesor){
        this.nombre = nombre;
        this.nrc = nrc;
        this.profesor = profesor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNrc() {
        return nrc;
    }

    public void setNrc(int nrc) {
        this.nrc = nrc;
    }

    public String getProfesor() {
        return profesor;
    }

    public void setProfesor(String profesor) {
        this.profesor = profesor;
    }

    @Override
    public String toString() {
        return nombre + ", nrc =" + nrc + ". " + profesor ;
    }

}
