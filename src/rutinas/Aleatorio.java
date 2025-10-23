
package rutinas;
public class Aleatorio {
//GENERAR NUMEROS ALEATORIOS
	public static int NAleatorio(int inf, int sup) {
		return (int) (inf + (Math.random() * (sup - inf)));
	}
	public static long NAleatorio(long inf, long sup) {
		return (long) (inf + ( Math.random() * (sup - inf)) );
	}
    public static double NAleatorioReal(double inf, double sup) {
        return inf + (Math.random() * (sup - inf));
    }

	public static boolean Volado() {
		return (NAleatorio(0,1)==0);
	}
//NOMBRES ALEATORIOS
	public static String NomAleatorio(int nNom, int nAp, boolean mujer){
		String nom="",masculino[]={"Juan", "Pedro", "Pablo", "Javier", "Carlos", "Luis", "Miguel", "Jose", "Antonio", "Manuel", "Francisco", "Daniel", "David", "Alejandro", "Jorge", "Mario", "Sergio", "Fernando", "Raul", "Angel", "Diego", "Alberto", "Ruben", "Andres", "Gonzalo", "Adrian", "Roberto", "Eduardo", "Emilio", "Hector", "Ignacio", "Victor", "Guillermo", "Oscar", "Marcos", "Samuel", "Ricardo", "Hugo", "Alfredo", "Felix", "Tomas", "Cesar", "Nicolas", "Erick", "Israel", "Joaquin", "Jesus", "Emanuel", "Esteban", "Bruno", "Julio", "Alvaro", "Felipe", "Abel", "Ernesto", "Hernan", "Rene", "Leonardo", "Santiago", "Arturo", "Nestor", "Rodrigo", "Alejo", "Gabriel", "Lucas", "Martin", "Ivan", "Pascual", "Federico", "Alex", "Lorenzo", "Vicente", "Mauricio", "Damian", "Maximiliano", "Marcial", "Agustin", "Gustavo", "Rafael", "Camilo", "Dario", "Simon", "Abraham", "Ezequiel", "Ismael", "Joel", "Kevin", "German", "Rogelio", "Ulises", "Valentin", "Aaron", "Benjamin", "Cristian", "Edgar"};
		String femenino[]= {"Maria", "Ana", "Laura", "Lucia", "Sara", "Carmen", "Marta", "Elena", "Isabel", "Paula", "Sofia", "Nuria", "Lorena", "Rosa", "Eva", "Monica", "Cristina", "Patricia", "Andrea", "Clara", "Natalia", "Raquel", "Luisa", "Beatriz", "Julia", "Teresa", "Silvia", "Pilar", "Ines", "Concepcion", "Victoria", "Alicia", "Margarita", "Esther", "Gloria", "Diana", "Belen", "Carolina", "Angela", "Marina", "Montserrat", "Antonia", "Lourdes", "Nieves", "Rocio", "Mercedes", "Adriana", "Ruth", "Irene", "Julieta", "Gabriela", "Manuela", "Maribel", "Celia", "Daniela", "Alba", "Aurora", "Carmela", "Sonia", "Tamara", "Almudena", "Gema", "Nerea", "Elisa", "Olga", "Cecilia", "Marisa", "Eloisa", "Araceli", "Beatriz", "Noelia", "Barbara", "Amparo", "Ainhoa", "Rebeca", "Lara", "Elsa", "Veronica", "Mireia", "Margarita", "Rafaela", "Esperanza", "Eugenia", "Celia", "Angela", "Lidia", "Iria", "Vanessa", "Cristina", "Iris", "Rita", "Elena", "Sandra", "Elvira", "Martina", "Leonor", "Judit", "Veronica", "Laura"};
		String apellidos[]= {"Garcia", "Fernandez", "Gonzalez", "Martinez", "Lopez", "Rodriguez", "Perez", "Sanchez", "Ramirez", "Torres", "Flores", "Vasquez", "Rojas", "Morales", "Alvarez", "Ruiz", "Diaz", "Alonso", "Gomez", "Navarro", "Serrano", "Hernandez", "Munoz", "Cruz", "Cabrera", "Ortega", "Gutierrez", "Moreno", "Castillo", "Romero", "Jimenez", "Silva", "Ortiz", "Nunez", "Sanchez", "Cortes", "Vargas", "Santiago", "Dominguez", "Arias", "Morales", "Iglesias", "Molina", "Castro", "Gonzales", "Ferrer", "Herrera", "Pascual", "Diez", "Vicente", "Martin", "Parra", "Bravo", "Lorenzo", "Alvarez", "Valero", "Esteban", "Pardo", "Pastor", "Mendez", "Hidalgo", "Calvo", "Leon", "Guerrero", "Aguilar", "Santos", "Vidal", "Marin", "Carrasco", "Cano", "Ibanez", "Lozano", "Pena", "Fuentes", "Carmona", "Reyes", "Gallego", "Vega", "Soler", "Mora", "Gimenez", "Garrido", "Otero", "Blanco", "Torres", "Ferrer", "Moya", "Ortega", "Rubio", "Galvez", "Saez", "Valle", "Segura", "Campos"};
		//boolean mujer = ( Aleatorio(0,1) == 1 );	
			if( mujer )  //CONCATENA n NOMBRES MASCULINOS
				for(int i=0; i<nNom; i++)
					nom+=femenino[ NAleatorio( 0,femenino.length-1 ) ]+" ";
			else //CONCATENA n NOMBRES FEMENINOS
				for(int i=0; i<nNom; i++)
					nom+=masculino[ NAleatorio( 0,masculino.length-1 ) ]+" ";
		//SEA HOMBRE O MUJER:
			for(int i=0; i<nAp; i++)  //CONCATENA n APELLIDOS
				nom+=apellidos[ NAleatorio( 0,apellidos.length-1 ) ]+" ";
		return nom.trim(); //QUITA BLANCO AL FINAL
	}
}