package CamilaCastro;

public class Persona {
 
	String nombre ;
	String apellido ;
	int edad;
	boolean casado;
	int numDocumento ;
	
	public Persona() { 
    }
	
	 public Persona(String nombre, String apellido, int edad,boolean casado ,int numeroDocumentoIdentidad) {
	        this.nombre = nombre; // "this" se refiere al atributo de la clase para diferenciarlo del parámetro.
	        this.apellido = apellido;
	        this.edad = edad;
	        this.casado = casado;
	        this.numDocumento = numeroDocumentoIdentidad;
	        
	    }

 	    public String getnombre() {
	        return nombre;
	    }

 	    public void setnombre(String nombre) {
	        this.nombre = nombre;
	    }

 	   public String getapellido() {
	        return apellido;
	    }

	    public void setapellido(String apellido) {
	        this.apellido = apellido;
	    }
	        public int getedad() {
		        return edad;
		    }

			public void setedad(int edad) {
		        this.edad = edad;
	    }
		    public boolean casado() {
				return casado;
			}
		    public void setcasado(boolean casado) {
				this.casado = casado;
			}
		    public int getnumeroDocumentoIdentidad() {
		        return numDocumento;
		    }

		    public void setnumeroDocumentoIdentidad(int numeroDocumentoIdentidad) {
		        this.numDocumento = numeroDocumentoIdentidad;

		    }
		    @Override
			public String toString() {
				return "Persona [nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad + ", casado=" + casado
						+ ", numDocumento=" + numDocumento + "]";
			}
		    public void mostrarDatos() {
				System.out.println( toString()  );
			}
		    }
