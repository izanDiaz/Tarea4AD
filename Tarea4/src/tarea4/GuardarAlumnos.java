package tarea4;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Scanner;
/**
 * Clase para guardar datos de alumnos en un fichero binario.
 * 
 * @author [Tu Nombre]
 */
public class GuardarAlumnos {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
        	//src/tarea5/ListaAlumnos.bat
            System.out.println("Introduce el nombre del fichero binario: ");
            String fichero = sc.nextLine();

            FileOutputStream ficheroEntrada=new FileOutputStream(fichero);
            ObjectOutputStream dataOS=new ObjectOutputStream(ficheroEntrada);
            /**
        	 * Método principal que guarda 5 alumnos en un fichero.
        	 */
            for (int i = 0; i < 5; i++) {
                System.out.println("Introduce los datos del alumno "+(i+1)+":");

                System.out.println("NIA: ");
                int nia=sc.nextInt();
                sc.nextLine();

                System.out.println("Nombre: ");
                String nombre=sc.nextLine();

                System.out.println("Apellidos: ");
                String apellidos=sc.nextLine();

                System.out.println("Género (M/F): ");
                char genero=sc.nextLine().charAt(0);

                System.out.println("Fecha de nacimiento (dd/mm/yyyy): ");
                String fechaNacimiento=sc.nextLine();

                System.out.println("Ciclo: ");
                String ciclo=sc.nextLine();

                System.out.println("Curso: ");
                String curso=sc.nextLine();

                System.out.println("Grupo: ");
                String grupo=sc.nextLine();

                Alumno alumno=new Alumno(nia, nombre, apellidos, genero, fechaNacimiento, ciclo, curso, grupo);
                dataOS.writeObject(alumno);

                System.out.println("Alumno guardado correctamente.\n");
            }

            dataOS.close();
            System.out.println("Todos los alumnos se han guardado en el fichero: "+fichero);
            sc.close();
        } catch (IOException e) {
            System.out.println("Error de escritura en el fichero: "+e.getMessage());
        }
    }
}
