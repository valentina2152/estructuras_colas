import java.util.ArrayList;

public class ColaPrioridad {
    private ArrayList<Paciente> pacientes;

    public ColaPrioridad() {
        pacientes = new ArrayList<>();
    }

    public void insertar(Paciente paciente) {
        // Primero se agrega el paciente al final del arreglo.
        pacientes.add(paciente);

        // Luego se sube hasta que el monticulo maximo quede ordenado.
        subir(pacientes.size() - 1);
    }

    public Paciente extraerMayorPrioridad() {
        if (estaVacia()) {
            return null;
        }

        // La raiz siempre tiene el paciente con mayor prioridad.
        Paciente pacienteMayorPrioridad = pacientes.get(0);

        // Se mueve el ultimo paciente a la raiz para poder eliminar la raiz anterior.
        Paciente ultimoPaciente = pacientes.remove(pacientes.size() - 1);

        if (!estaVacia()) {
            pacientes.set(0, ultimoPaciente);

            // Se baja la nueva raiz hasta recuperar el orden del monticulo.
            bajar(0);
        }

        return pacienteMayorPrioridad;
    }

    public boolean estaVacia() {
        return pacientes.isEmpty();
    }

    public void subir(int indice) {
        // Mientras el paciente actual tenga mayor prioridad que su padre, se intercambian.
        while (indice > 0) {
            int indicePadre = (indice - 1) / 2;

            if (pacientes.get(indice).getPrioridad() <= pacientes.get(indicePadre).getPrioridad()) {
                break;
            }

            intercambiar(indice, indicePadre);
            indice = indicePadre;
        }
    }

    public void bajar(int indice) {
        // Se compara el paciente actual con sus hijos y se baja si algun hijo tiene mayor prioridad.
        while (true) {
            int indiceHijoIzquierdo = 2 * indice + 1;
            int indiceHijoDerecho = 2 * indice + 2;
            int indiceMayor = indice;

            if (indiceHijoIzquierdo < pacientes.size()
                    && pacientes.get(indiceHijoIzquierdo).getPrioridad() > pacientes.get(indiceMayor).getPrioridad()) {
                indiceMayor = indiceHijoIzquierdo;
            }

            if (indiceHijoDerecho < pacientes.size()
                    && pacientes.get(indiceHijoDerecho).getPrioridad() > pacientes.get(indiceMayor).getPrioridad()) {
                indiceMayor = indiceHijoDerecho;
            }

            if (indiceMayor == indice) {
                break;
            }

            intercambiar(indice, indiceMayor);
            indice = indiceMayor;
        }
    }

    public void intercambiar(int i, int j) {
        Paciente temporal = pacientes.get(i);
        pacientes.set(i, pacientes.get(j));
        pacientes.set(j, temporal);
    }
}
