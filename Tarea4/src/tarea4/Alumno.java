package tarea4;
import java.io.Serializable;
/**
 * Clase que representa a un alumno con sus datos personales y académicos.
 * 
 * @author [Tu Nombre]
 */
public class Alumno implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private int nia;
    private String nombre;
    private String apellidos;
    private char genero;
    private String fechaNacimiento;
    private String ciclo;
    private String curso;
    private String grupo;
    /**
     * Constructor para crear un objeto Alumno.
     */
    public Alumno(int nia, String nombre, String apellidos, char genero, String fechaNacimiento, String ciclo, String curso, String grupo) {
    	this.nia=nia;
        this.nombre=nombre;
        this.apellidos=apellidos;
        this.genero=genero;
        this.fechaNacimiento=fechaNacimiento;
        this.ciclo=ciclo;
        this.curso=curso;
        this.grupo=grupo;
    }
    /**
     * Devuelve una representación en String de los datos del alumno.
     */
    @Override
    public String toString() {
        return "Alumno{NIA="+nia+", Nombre="+nombre+", Apellidos="+apellidos+", Género="+genero+", FechaNacimiento="+fechaNacimiento+", Ciclo="+ciclo+", Curso="+curso+", Grupo="+grupo+"}";
    }
	public int getNia() {
		return nia;
	}
	public void setNia(int nia) {
		this.nia = nia;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getApellidos() {
		return apellidos;
	}
	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}
	public char getGenero() {
		return genero;
	}
	public void setGenero(char genero) {
		this.genero = genero;
	}
	public String getFechaNacimiento() {
		return fechaNacimiento;
	}
	public void setFechaNacimiento(String fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}
	public String getCiclo() {
		return ciclo;
	}
	public void setCiclo(String ciclo) {
		this.ciclo = ciclo;
	}
	public String getCurso() {
		return curso;
	}
	public void setCurso(String curso) {
		this.curso = curso;
	}
	public String getGrupo() {
		return grupo;
	}
	public void setGrupo(String grupo) {
		this.grupo = grupo;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
    
}
