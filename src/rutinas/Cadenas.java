package rutinas;
public class Cadenas {
//CREA UNA CADENA DE LONGITUD FIJA
	public static String LongitudFija(String txt, int longitud){
		if(txt.length()>longitud) return txt.substring(0,longitud);
			for(int i=txt.length(); i<longitud; i++) txt+=(char)0;
		return txt;
	}
//JUSTIFICAR CADENA DE LONGITUD FIJA CON ESPACIOS EN BLANCO
	public static String CentraCadena(String txt,int nChars){
			if(txt.length()<1) return PonSeparador(txt,nChars,' ',false);
		txt=txt.trim();
			if(txt.length()>nChars) return txt.substring(0,nChars);
		int dif=(int)((nChars-txt.length())/2);
		txt=PonSeparador( ( PonSeparador(txt,dif,' ',true) ), dif, ' ' , false);
		return (txt.length()==nChars)? txt : txt+' ';
	}
//AÑADE A LA CADENA n SEPARADORES AL INICIO O AL FINAL
	public static String PonSeparador(String txt, int nCar, char separador,  boolean ponerAlInicio){
			if(ponerAlInicio)
				for(int i=0; i<nCar; i++) txt=separador+txt;
			else
				for(int i=0; i<nCar; i++) txt+=separador;
		return txt;
	}
	public static String PonSeparadorCiclico(String txt, int ciclo, char separador ){
		int nCar = txt.length();
		String salida = "";
			for(int i=0,j=1; i<nCar; i++, j++ ) {
				salida+=txt.charAt(i);
					if( j%ciclo==0 ) salida+=separador;
			}
		return salida;
	}
//DEJA SOLO UN ESPACIO EN BLANCO ENTRE CADA PALABRA
	public static String MiTrim(String txt) {
			if(txt.length()==0) return "";
		String aux="";
			for(int pos=0; pos<txt.length(); pos++)
				if(txt.charAt(pos)!=32){ 
					aux+=txt.charAt(pos);
						if( (pos+1)<txt.length() && txt.charAt(pos+1)==32){
						aux+=(char)32; pos++;
						}
				}
		return aux.trim(); //QUITA EL ULTIMO BLANCO 
	}
//MUESTRA EL CODIGO ASCII
	public static void ASCII() {
		for(int i=0; i<256; i++)
			System.out.println("["+i+"]: ["+(char)i+"]");
	}
}
