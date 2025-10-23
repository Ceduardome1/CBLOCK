package traduccion;
import java.util.Vector;

import binario.*;
import compilador.Traduccion;
import estructuras.Cola;
import intermedio.*;
import lexemas.*;

public class Aritmetica {
	private static Seccion salida;
	private static byte mm, tamReg;
	private static Modalidades mod;
	private static boolean entero;
	private static Vector< Operable > lista;
	private static int posPrimero=0; 
	
		public static void AsignaOperacion( CodigoAL inst, Seccion code ) {
			salida = code;
			Cola< Tokens > args = inst.getArgumentos();
			Cola< Tokens >.Nodo nodo = args.getInicio();
			Alfabeto tipoOp = inst.getTipoDato();
			tamReg=1; usarResAux = true; asignar = false;
				switch( tipoOp ) {
					case Alfabeto.ENTERO :
						entero = true;
						tamReg = Ensamblador.nBytesDW;
					break;
					case Alfabeto.DECIMAL :
						entero = false;
						tamReg = Ensamblador.nBytesDD;
					break;
					default:
				}
			regMain = new Registro ( Registros.ACUM, tamReg );
			regAux = new Registro ( Registros.BASE, tamReg );
			regResSum = new Registro ( Registros.CONT, tamReg );
			regResAux = new Registro ( Registros.DATA, tamReg );
	
			lista = new Vector< Operable >();
				for(; nodo!=null; nodo= nodo.getSig() ) lista.add( nodo.getDato() );
		//TRADUCIR LA EXPRESION POSTFIJA:
			do {
				boolean existeOperador; posPrimero=0; 
					do {
						destino = lista.remove( posPrimero );
						origen = lista.remove( posPrimero );
						operador = lista.remove( posPrimero );
						
						existeOperador = ( operador.getTipoOperador() == Operadores.valorIm )?
							Alfabeto.esAritmetico( operacion = ( (Tokens) operador).getToken() ) : false;
						
							if( existeOperador ) GeneraInstruccion();
							else {
								Enlistar( destino, origen, operador );
								posPrimero++;
							}
											
					} while ( !existeOperador );
		
			} while( lista.size()>2 );
			
		}

		private static void Enlistar( Operable primero, Operable segundo, Operable tercero ) {
			 lista.add( posPrimero, primero );
			 lista.add( posPrimero+1, segundo );
			 lista.add( posPrimero+2, tercero );
		}
		private static void EnlistarResultado( Operable res ) {
			 lista.add( posPrimero, res );
		}
		
private static Alfabeto operacion;
private static Operable destino, origen, operador, aux1, aux2;
private static Registro reg, r_m, regMain, regAux, regResAux, regResSum;
private static OpCodes opAct;
private static ValorIM memoria, valor;
private static Cola< BitsEspeciales > bits;
private static boolean destinoEsReg, origenEsReg, destinoEsMem, origenEsMem,
destinoEsVal, origenEsVal, usarResAux, asignar;
		private static void GeneraInstruccion() {
			ClasificaOperando();		
			boolean ambosMemoria = destinoEsMem && origenEsMem;
			boolean ambosVal = destinoEsVal && origenEsVal;
				
				boolean esMultDiv = operacion == Alfabeto.MULT || operacion == Alfabeto.DIV;
				if( esMultDiv ) {	
						if( ambosMemoria ) {
							CargaEnRegistroEnlistando( destino, origen );
							return;
						}
					
						if( ambosVal ) {
							CargaEnRegistroAmbosEnlistando();
							return;
						}	

						if( destinoEsVal ) {
							CargaEnRegistroEnlistando( destino, origen );
							return;
						}
						
						if( origenEsVal ) {
							CargaEnRegistroEnlistando( origen, destino );
							return;
						}
						
					HazMultDiv();
					return;
				}

				if( ambosVal ) {
					CargaEnRegistroEnlistando( destino, origen );
					return;
				}
				
				if( ambosMemoria) {
					CargaEnRegistroEnlistandoInvertido( destino, origen );
					return;
				}
				
				if( destinoEsVal ) {
					aux1 = destino;
					destino = origen;
					origen = aux1;
				}
				
			GuardaInstruccion( operacion );
				if( !asignar ) EnlistarResultado( destino );
		}

		private static void HazMultDiv() {
			CargaEnRegistroAmbos();		
			GuardaInstruccion( operacion );
			destino = ( usarResAux )? regResAux : regMain;
			usarResAux = false;
				if( destino == regResAux ) {
					origen = regMain; //MOV CX <- AX
					GuardaInstruccion( Alfabeto.ASIG );
				}
			EnlistarResultado( destino );
		}
		
//RUTINAS DE REGISTROS:
		private static void CargaEnRegistroAmbos() {
			ClasificaOperando();		
			aux1 = destino; aux2 = origen;
			
				if( destinoEsMem
				|| ( destinoEsReg && ((Registro)destino != regMain ) ) ) { //MOV AX ?
					destino = regMain;
					origen = aux1;
					GuardaInstruccion( Alfabeto.ASIG );
					aux1=regMain;
					origen = aux2;
				}
	
				if( origenEsReg && ((Registro)origen != regAux ) ) { //MOV BX ?
					destino = regAux;
					origen = aux2;
					GuardaInstruccion( Alfabeto.ASIG );
					aux2=regAux;
				}
			destino = aux1;
			origen = aux2;
		}
	
		private static void CargaEnRegistroAmbosEnlistando() {
			aux1 = destino; aux2 = origen;
			destino = regMain;
			origen = aux1;
			GuardaInstruccion( Alfabeto.ASIG );

			destino = regAux;
			origen = aux2;
			GuardaInstruccion( Alfabeto.ASIG );
			
			Enlistar( regMain, regAux, operador );
			return;
		}
		
		private static void CargaEnRegistro(Operable primero, Operable segundo) {
				Registro reg = ( Alfabeto.getJerarquia( operacion ) == 1 )?
					regResSum : regMain;
			aux1 = primero; aux2 = segundo;
			destino = reg;
			origen = aux1;
			GuardaInstruccion( Alfabeto.ASIG );
			aux1 = reg;
		}
		private static void CargaEnRegistroEnlistando( Operable vaAlRegistro, Operable vaAlaLista ) {
			CargaEnRegistro( vaAlRegistro, vaAlaLista );
			Enlistar( aux1, aux2, operador );
		}
		private static void CargaEnRegistroEnlistandoInvertido(Operable primero, Operable segundo) {
			CargaEnRegistro( primero, segundo );
			Enlistar( aux2, aux1, operador );			
		}
		
		private static void setModalidad() {
			mm=0; memoria = valor = null; 
			bits = new Cola< BitsEspeciales >();
			reg = r_m = null;
			boolean codeCorto=false;
			ClasificaOperando();
					
					if( destinoEsReg && origenEsVal ) {
						mm=3; mod = Modalidades.v_reg;
						setValor( ( (Tokens)origen).getLexema() );
						reg = (Registro) destino;
						codeCorto = true;
					}
					else if( destinoEsMem && origenEsVal ) {
						mod = Modalidades.v_mem;
						setDir( Alfabeto.getAtributo( (Tokens)destino) );
						setValor( ( (Tokens)origen).getLexema() );
					}
					else if(  destinoEsReg && origenEsReg ) {
						mm=3; mod = Modalidades.reg_reg;
						r_m = (Registro) origen;
						reg = (Registro) destino;
					}
					else if( destinoEsReg && origenEsMem ) {
						mod = Modalidades.reg_mem;
						setDir( Alfabeto.getAtributo( (Tokens)origen) );
						reg = (Registro) destino;
					}
					else if( destinoEsMem && origenEsReg ) {
						mod = Modalidades.reg_mem;
						bits.Mete( BitsEspeciales.d );
						setDir( Alfabeto.getAtributo( (Tokens)destino) );
						reg = (Registro) origen;
					}
				
				if ( tamReg > 1 )
					if( codeCorto ) bits.Mete( BitsEspeciales.w1 );
					else bits.Mete( BitsEspeciales.w2 );
					
		}

//OP CODE:
		private static void ClasificaOperando() {
			Operadores opPrimero =  destino.getTipoOperador();
			Operadores opSegundo =  origen.getTipoOperador();
			destinoEsReg = opPrimero == Operadores.reg;
			origenEsReg = opSegundo == Operadores.reg;
			destinoEsMem = ( opPrimero == Operadores.memIm 
			|| opPrimero == Operadores.memInd );				
			origenEsMem = ( opSegundo == Operadores.memIm 
			|| opSegundo == Operadores.memInd );
			destinoEsVal = opPrimero == Operadores.valorIm;
			origenEsVal = opSegundo == Operadores.valorIm;	
		}

		private static void setValor( String num ) {
				if( entero ) {
					valor = new ValorIM( Ensamblador.nBytesDW, TiposValoresIM.ent );
					valor.representaEntero( Integer.parseInt( num ) );
				} else {
					valor = new ValorIM( Ensamblador.nBytesDD, TiposValoresIM.dec );
					valor.representaFlotante( Float.parseFloat( num ) );
				}
		}
		
		private static void setDir( Atributo atrib ) {
			memoria = new ValorIM( Ensamblador.nBytesDir, TiposValoresIM.dir, atrib.getLexema() );
			memoria.representaEntero( atrib.getDirMem() );
		}
	
		private static void setOpCode( Alfabeto operacion ) {
					switch( operacion ) {
					case ASIG:
							switch ( mod ) {
								case v_reg:
									opAct = OpCodes.MOV_IM_REG;
								break;
								case v_mem:
									opAct = OpCodes.MOV_IM_RM;
								break;
								case reg_reg: case reg_mem:
									opAct = OpCodes.MOV_REG_RM;
								default:
							}
					break;
					case SUMA:
							switch ( mod ) {
								case v_reg:
									opAct = OpCodes.ADD_IM_RM;
								break;
								case v_mem:
									opAct = OpCodes.ADD_IM_RM;
								break;
								case reg_reg: case reg_mem:
									opAct = OpCodes.ADD_REG_RM;
								default:
							}
					break; 
					case RESTA:
							switch ( mod ) {
								case v_reg:
									opAct = OpCodes.SUB_IM_RM;
								break;
								case v_mem:
									opAct = OpCodes.SUB_IM_RM;
								break;
								case reg_reg: case reg_mem:
									opAct = OpCodes.SUB_REG_RM;
								default:
							}
					break;
					case MULT:
						reg = null;
						opAct = OpCodes.MUL_RM_REG;
					break;
					case DIV:	
						reg = null;
						opAct = OpCodes.DIV_RM_REG;
					break;
					default:
			}
		}
		private static void GuardaInstruccion(Alfabeto op) {
			setModalidad();
			setOpCode( op );
			Traduccion.AgregaCode( salida, opAct, reg, r_m, memoria, valor, mm, bits );
				if( Alfabeto.getJerarquia(operacion) == 1 ) {
						if( !(origenEsReg) && destinoEsReg && destino!=regResAux) destino = regResSum;
					usarResAux=true;
				}
		}
}