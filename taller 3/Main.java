public class Main {
    public static void main(String[] args) {
        ArbolBST arbol = new ArbolBST();

        arbol.insertar(50, "Hato La Aurora", "Hato Corozal");
        arbol.insertar(30, "Finca El Encanto", "Yopal");
        arbol.insertar(70, "Hacienda La Esperanza", "Aguazul");
        arbol.insertar(20, "Finca San Isidro", "Nunchía");
        arbol.insertar(40, "Hato Caribayona", "Paz de Ariporo");
        arbol.insertar(60, "Finca Las Brisas", "Tauramena");
        arbol.insertar(80, "Hacienda La Palma", "Maní");
        arbol.insertar(10, "Finca El Porvenir", "Pore");
        arbol.insertar(25, "Finca Las Garzas", "Trinidad");
        arbol.insertar(35, "Hato La Cabaña", "Orocué");
        arbol.insertar(45, "Finca Buenavista", "Monterrey");

        arbol.preOrden();
        arbol.inOrden();
        arbol.postOrden();

        NodosBST encontrado = arbol.buscar(45);
        if (encontrado != null) {
            System.out.println("\nBúsqueda código 45: " + encontrado.NombreFinca + " (" + encontrado.Municipio + ")");
        } else {
            System.out.println("\nBúsqueda código 45: No encontrado");
        }
    }
}