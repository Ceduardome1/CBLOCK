package binario;
public enum BitsEspeciales { 
	d(1), w1(3), w2(0), s(1); 
	private byte iBit;
	private BitsEspeciales( int iBit ) { this.iBit = (byte)iBit; }
	public byte getIBit() { return iBit; }
}