class Nodo {
	
	private int dato;
	private Nodo nodoSiguiente;

	public Nodo() {}

	public Nodo(int dato) {
		this.dato = dato;
	}

	public int getDato() {
		return dato;
	}

	public void setDato(int dato) {
		this.dato = dato;
	}
	
	public Nodo getNodoSiguiente() {
		return nodoSiguiente;
	}

	public void setNodoSiguiente(Nodo nodoSiguiente) {
		this.nodoSiguiente = nodoSiguiente;
	}

	@Override
	public String toString() {
		return "[" + dato + "]";
	}
	
	
}

/* Operaciones para la LISTA ENLAZADA 
 * 	1) Crear LISTA
 * 	2) Agregar NODO
 * 		2.1) Al FINAL
 * 		2.2) Al INICIO
 * 		2.3) En un lugar especifico 
 * 
 * 	3) Eliminar NODO
 * 		3.1) Del FINAL
 * 		3.2) Del INICIO
 * 		3.3) De un lugar ESPECIFICO
 * 
 * 	4) Mostrar NODO especifico (BUSCAR)
 * 
 * 	5) Mostrar ELEMENTOS (TODOS)
 * 
 */




class ListaEnlazada {

	Nodo nodoInicio;
	Nodo nodoFin;
	int cantidad; 

	
	public ListaEnlazada() {
		
		
		nodoInicio = nodoFin = null;
		cantidad = 0;
		
	}

	
	
	
	public boolean listaVacia() {
		
		
		return nodoInicio == null;
		
	}
	
	
	

	
	public void agregarElementoAlInicio(int dato) {

		Nodo nuevoNodo = new Nodo(dato);

		if (listaVacia()) { 
			nodoInicio = nodoFin = nuevoNodo;
		} else { 
			nuevoNodo.setNodoSiguiente(nodoInicio);
			nodoInicio = nuevoNodo;
		}

		cantidad++;
	}

	
	
	public void agregarElementoAlFinal(int dato) {

		Nodo nuevoNodo = new Nodo(dato);

		if (listaVacia()) { 
			nodoInicio = nodoFin = nuevoNodo;
		} else {
			nodoFin.setNodoSiguiente(nuevoNodo); 
			nodoFin = nuevoNodo; 
		}

		cantidad++;
	}

	
	public void insertarEnPosicion(int dato, int posicion) {

		
		if (posicion <= 1) { 
			agregarElementoAlInicio(dato);
			return;
		}

		if (posicion > cantidad) { 
			agregarElementoAlFinal(dato);
			return;
		}

		
		Nodo nuevoNodo = new Nodo(dato);
		Nodo nodoActual = nodoInicio;
		
		int contador = 1;

		
		
		while (contador < posicion - 1) {
			nodoActual = nodoActual.getNodoSiguiente();
			contador++;
			
		}

		nuevoNodo.setNodoSiguiente(nodoActual.getNodoSiguiente());
		nodoActual.setNodoSiguiente(nuevoNodo);

		cantidad++;
	}

	
	public void eliminarDelInicio() {
		
		if (listaVacia()) {
			
			System.out.println("La lista está vacía, no se puede eliminar.");
			return;
			
		}

		nodoInicio = nodoInicio.getNodoSiguiente();
		
		if (nodoInicio == null) { 
			nodoFin = null;
		}
		cantidad--;
	}

	
	public void eliminarDelFinal() {
		
		
		if (listaVacia()) {
			System.out.println("La lista está vacía, no se puede eliminar.");
			return;
		}

		if (nodoInicio == nodoFin) { 
			nodoInicio = nodoFin = null;
			
		} else {
			
			Nodo nodoActual = nodoInicio;
			while (nodoActual.getNodoSiguiente() != nodoFin) {
				
				nodoActual = nodoActual.getNodoSiguiente();
			}
			
			
			nodoFin = nodoActual;
			nodoFin.setNodoSiguiente(null);
			
			
		}

		cantidad--;
	}

	
	public void eliminarElemento(int dato) {

		if (listaVacia()) {
			System.out.println("Lista vacía, no se puede eliminar.");
			return;
		}

		if (nodoInicio.getDato() == dato) { 
			eliminarDelInicio();
			return;
		}

		Nodo nodoActual = nodoInicio;
		Nodo nodoAnterior = null;

		
		
		while (nodoActual != null && nodoActual.getDato() != dato) {
			
			nodoAnterior = nodoActual;
			nodoActual = nodoActual.getNodoSiguiente();
			
			
		}

		if (nodoActual == null) {
			System.out.println("Elemento no encontrado.");
			
			
		} else {
			
			
			nodoAnterior.setNodoSiguiente(nodoActual.getNodoSiguiente());
			
			if (nodoActual == nodoFin) {
				
				nodoFin = nodoAnterior;
			}
			cantidad--;
			
			
			System.out.println("Elemento eliminado: " + dato);
		}
	}


	
	public void eliminarEnPosicion(int posicion) {

		if (listaVacia()) {
			System.out.println("Lista vacía, no se puede eliminar.");
			
			
			return;
		}

		
		if (posicion <= 1) {
			
			eliminarDelInicio();
			return;
		
			
		}

		if (posicion >= cantidad) {
			
			eliminarDelFinal();
			return;
		}
		
		

		Nodo nodoActual = nodoInicio;
		Nodo nodoAnterior = null;
		int contador = 1;

		
		while (contador < posicion) {
			
			nodoAnterior = nodoActual;
			
			
			nodoActual = nodoActual.getNodoSiguiente();
			contador++;
		}

		nodoAnterior.setNodoSiguiente(nodoActual.getNodoSiguiente());
		cantidad--;
		
	}

	
	
	public void mostrarCantidad() {
		System.out.println("Cantidad de elementos en la lista: " + cantidad);
	}

	
	
	
	public void mostrarElementos() {

		
		if (listaVacia()) {
			System.out.println("La lista está vacía.");
			return;
		}
		

		Nodo nodoActual = nodoInicio;

		while (nodoActual != null) {
			
			System.out.print("[" + nodoActual.getDato() + "] ==> ");
			nodoActual = nodoActual.getNodoSiguiente();
			
		}
		System.out.println("null");
		
		
	}
}





public class PruebaListaEnlazadaEstatica {

	public static void main(String[] args) {

		ListaEnlazada le = new ListaEnlazada();

		
		
		le.agregarElementoAlInicio(10);
		le.agregarElementoAlFinal(20);
		le.agregarElementoAlInicio(5);
		le.insertarEnPosicion(15, 3);

		System.out.println("\nLista actual:");
		le.mostrarElementos();
		le.mostrarCantidad();

		
		
		
		le.eliminarDelInicio();
		le.eliminarDelFinal();
		le.eliminarElemento(15);

		System.out.println("\nLista después de eliminaciones:");
		le.mostrarElementos();
		le.mostrarCantidad();
	}


}

