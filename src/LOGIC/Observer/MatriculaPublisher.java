package LOGIC.Observer;

import java.util.ArrayList;
import java.util.List;

public class MatriculaPublisher {

    private static final MatriculaPublisher instancia
            = new MatriculaPublisher();

    private final List<MatriculaObserver> observadores
            = new ArrayList<>();

    private MatriculaPublisher() {
    }

    public static MatriculaPublisher getInstance() {
        return instancia;
    }

    public void suscribir(MatriculaObserver observer) {

        if (observer != null
                && !observadores.contains(observer)) {

            observadores.add(observer);
        }
    }

    public void notificar() {

        for (MatriculaObserver observer : observadores) {
            observer.actualizarDatos();
        }
    }
}
