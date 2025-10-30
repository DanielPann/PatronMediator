package Mediator;



public class Main {
    public static void main(String[] args) {
        ProjectManager mediador = new ProjectManager();

        Usuario dev = new Desarrollador(mediador, "Juan");
        Usuario tester = new Tester(mediador, "Ana");
        Usuario gerente = new Gerente(mediador, "Luis");
        Usuario pmUser = new ProjectManagerUsuario(mediador, "Daniel");

        mediador.registrarUsuario(dev);
        mediador.registrarUsuario(tester);
        mediador.registrarUsuario(gerente);
        mediador.registrarUsuario(pmUser);

        dev.enviar("He terminado el módulo de autenticación. Por favor, pruébenlo.");
        tester.enviar("Encontré un bug en el módulo.");
        pmUser.enviar("Se corrigió el bug, se notificará al gerente.");
        gerente.enviar("Excelente trabajo equipo, el sprint ha sido completado.");
    }
}