/*
 * ID: 22170724.
 * ALUMNO: MEZA ESCOBAR CÉSAR EDUARDO
 * DOCENTE: DR.CLEMENTE GARCIA GERARDO.
 * ENTREGA: 24/02/25. 
 * DESCRIPCION: RUTINAS DE VALIDACIONES.
 */
package rutinas;
public class Validaciones {
		public static void ImprimeASCII() {
			System.out.println("TABLA CODIGO ASCII:");
				for(int i=0; i<256; i++) System.out.println("CARACTER ["+i+"]: '"+(char) i+"'");
		}

		public static boolean ValidaChar(String c) {
				if(c.length()!=1) return false;
			return ( (CadenaTexto(c) || CadenaNumerica(c)) );	
		}

	//VALIDA QUE LA CADENA SOLO CONTENGA NUMEROS
		public static boolean CadenaNumerica(String txt){
				for(int i=0; i<txt.length(); i++)
					if(txt.charAt(i)<48 || txt.charAt(i)>57) return false;
			return true;
		}
		
	//PERMITE NUMEROS NEGATIVOS Y DECIMALES
		public static boolean ValidaReales(String txt){
			//SI EL PRIMER VALOR ES EL SIGNO NEGATIVO
			if(txt.charAt(0)!='-')
				if(txt.charAt(0)<48 || txt.charAt(0)>57) return false;
			boolean puntoDecimal=false;
			for(int i=1; i<txt.length(); i++)
				if(txt.charAt(i)<48 || txt.charAt(i)>57)
					if(!puntoDecimal) { 
							if(txt.charAt(i)==46) puntoDecimal=true;
					} else return false;
			return true;
		}
	
	//DEJA SOLO LOS NUMEROS EN UNA CADENA
	public static String ParteNumerica( String txt ){
		String salida="";
			for(int i=0; i<txt.length(); i++)
				if(txt.charAt(i)>47 && txt.charAt(i)<58) salida+=txt.charAt(i);
		return salida;
	}
		
	//VALIDA QUE LA CADENA SOLO CONTENGA LETRAS	
		public static boolean CadenaTexto(String txt){
				for(int i=0; i<txt.length(); i++) {
				//CASO MAYUSCULAS
					if(txt.charAt(i)<65) return false;
					else if(txt.charAt(i)>90) //PUEDE SER MINUSCULA
						if(txt.charAt(i)<97 || txt.charAt(i)>122) return false;
				}
			return true;
		}
		
	//DEJA SOLO LAS LETRAS EN UNA CADENA
		public static String QuitaSimbolos(String txt){
			String salida="";
				for(int i=0; i<txt.length(); i++)
					if( (txt.charAt(i)>64 && txt.charAt(i)<91)
						|| (txt.charAt(i)>96 && txt.charAt(i)<123) ) {
						salida+=txt.charAt(i);
					}
			return salida;
		}
}
