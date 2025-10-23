package rutinas;
public class Numeros {
//RETORNA EL VALOR ABSOLUTO DE UN NUMERO
	public static double Abs(double x) {
		return (x<0)? x*(-1): x;
	}
//RETORNA UN NUMERO ELEVADO A UNA POTENCIA
	public static int Pow(int base, int exp){
		return (exp>0)? base*Pow(base,exp-1): 1;
	}	
	
	public static boolean esPrimo(long numero) {
	        if (numero <= 1) return false;
	        
	        for (int i = 2; i <= Math.sqrt(numero); i++) 
	            if (numero % i == 0) return false;
        return true; 
	}
}
