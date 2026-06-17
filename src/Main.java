public class Main {
    public static void main(String[] args) {
        ColaPrioridad colaUrgencias = new ColaPrioridad();

        colaUrgencias.insertar(new Paciente("Ana", 2));
        colaUrgencias.insertar(new Paciente("Luis", 5));
        colaUrgencias.insertar(new Paciente("Carlos", 1));
        colaUrgencias.insertar(new Paciente("María", 4));
        colaUrgencias.insertar(new Paciente("Sofía", 3));

        System.out.println("Orden de atención:");

        while (!colaUrgencias.estaVacia()) {
            Paciente pacienteAtendido = colaUrgencias.extraerMayorPrioridad();
            System.out.println(pacienteAtendido);
        }
    }
}
