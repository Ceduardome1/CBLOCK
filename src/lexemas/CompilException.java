package lexemas;
public class CompilException extends Exception{
	private static final long serialVersionUID = 1L;
	private lexemas.Error error;
		public CompilException(Error error){
			this.error=error;
		}
		public lexemas.Error getError() {
			return error;
		}
}
