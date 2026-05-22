public class NodosBST {
    int Codigo;
    String NombreFinca;
    String Municipio;
    NodosBST Izquierdo, Derecho;

    public NodosBST(int codigo, String nombreFinca, String municipio) {
        this.Codigo = codigo;
        this.NombreFinca = nombreFinca;
        this.Municipio = municipio;
        this.Izquierdo = null;
        this.Derecho = null;
    }
}