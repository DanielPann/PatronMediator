package Mediator;

class ProjectManagerUsuario extends Usuario {

    public ProjectManagerUsuario(Mediator mediador, String nombre) {
        super(mediador, nombre);
    }

    @Override
    public void enviar(String mensaje) {
        System.out.println(nombre + " (Project Manager) envía: " + mensaje);
        mediador.enviarMensaje(mensaje, this);
    }

    @Override
    public void recibir(String mensaje, String remitente) {
        System.out.println(nombre + " (Project Manager) recibe de " + remitente + ": " + mensaje);
    }
}