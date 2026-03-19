package CamilaCastro;

public class Main {
     public static void main(String[] args) {
    	Persona persona1 = new Persona( "Nadia" , "Cachi", 17, false, 48273737);
 		System.out.println("Datos de la primera persona: " + persona1.getnombre() );
		
		persona1.mostrarDatos();
		
	
 		Persona persona2 = new Persona();
		
		persona2.setnombre("Kiara");
		persona2.setapellido("Olivares");
		persona2.setedad(17);
		persona2.setcasado(false);
		persona2.setnumeroDocumentoIdentidad(48237243);
		
		System.out.println("Datos de la segunda persona: " + persona2.getnombre() );
		persona2.mostrarDatos();
    	
}
}
