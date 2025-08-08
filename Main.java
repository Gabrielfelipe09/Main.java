class Evento {
 String titulo;
 int participantes;

    public Evento(String titulo, int participantes) {
        this.titulo = titulo;
        this.participantes = participantes;
    }
}

    public class Main {
    public static void main(String[] args) {
        Evento[] eventos = new Evento[5];


        eventos[0] = new Evento("Corrida", 700);
        eventos[1] = new Evento("Vôlei", 250);
        eventos[2] = new Evento("Tiro ao alvo", 650);
        eventos[3] = new Evento("Cinema", 800);
        eventos[4] = new Evento("Abertura", 500);

        System.out.println("Eventos com mais de 500 participantes");
        int totalParticipantes = 0;
        int numeroEventos = 0;
        for ( Evento evento : eventos) {
            if (evento.participantes > 500) {
                System.out.println("Nome: " + evento.titulo + ", Participantes: " + evento.participantes);
            }
            
            totalParticipantes += evento.participantes;
            numeroEventos++;
        }

        System.out.println("\nMédia de participantes");
        if (numeroEventos > 0) {
            double mediaparticipantes = (double) totalParticipantes / numeroEventos;
            System.out.printf("A média de participantes é: " + mediaparticipantes);
        } 
    }
    }

