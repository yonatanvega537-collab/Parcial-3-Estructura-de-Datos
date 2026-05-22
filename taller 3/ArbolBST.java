public class ArbolBST {
    private NodosBST Raiz;

    public ArbolBST() {
        this.Raiz = null;
    }

    public void insertar(int Codigo, String Nombre, String Municipio) {
        Raiz = insertarRec(Raiz, Codigo, Nombre, Municipio);
    }

    private NodosBST insertarRec(NodosBST nodo, int Codigo, String Nombre, String Municipio) {
        if (nodo == null) {
            return new NodosBST(Codigo, Nombre, Municipio);
        }
        if (Codigo < nodo.Codigo) {
            nodo.Izquierdo = insertarRec(nodo.Izquierdo, Codigo, Nombre, Municipio);
        } else if (Codigo > nodo.Codigo) {
            nodo.Derecho = insertarRec(nodo.Derecho, Codigo, Nombre, Municipio);
        }
        return nodo;
    }

    public NodosBST buscar(int Codigo) {
        return buscarRec(Raiz, Codigo);
    }

    private NodosBST buscarRec(NodosBST nodo, int Codigo) {
        if (nodo == null || nodo.Codigo == Codigo) {
            return nodo;
        }
        if (Codigo < nodo.Codigo) {
            return buscarRec(nodo.Izquierdo, Codigo);
        }
        return buscarRec(nodo.Derecho, Codigo);
    }

    public void preOrden() {
        System.out.print("PreOrden:  ");
        preOrdenRec(Raiz);
        System.out.println();
    }

    private void preOrdenRec(NodosBST nodo) {
        if (nodo != null) {
            System.out.print(nodo.Codigo + " ");
            preOrdenRec(nodo.Izquierdo);
            preOrdenRec(nodo.Derecho);
        }
    }

    public void inOrden() {
        System.out.print("InOrden:   ");
        inOrdenRec(Raiz);
        System.out.println();
    }

    private void inOrdenRec(NodosBST nodo) {
        if (nodo != null) {
            inOrdenRec(nodo.Izquierdo);
            System.out.print(nodo.Codigo + " ");
            inOrdenRec(nodo.Derecho);
        }
    }

    public void postOrden() {
        System.out.print("PostOrden: ");
        postOrdenRec(Raiz);
        System.out.println();
    }

    private void postOrdenRec(NodosBST nodo) {
        if (nodo != null) {
            postOrdenRec(nodo.Izquierdo);
            postOrdenRec(nodo.Derecho);
            System.out.print(nodo.Codigo + " ");
        }
    }
}