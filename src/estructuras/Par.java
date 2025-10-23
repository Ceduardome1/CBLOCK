package estructuras;
public class Par <Dato, Dato1>{
	private Dato x;
	private Dato1 y;
		public Par( Dato x, Dato1 y ) {
			this.x = x;
			this.y = y;
		}
		public Dato getX() {
			return x;
		}
		public Dato1 getY() {
			return y;
		}
}
