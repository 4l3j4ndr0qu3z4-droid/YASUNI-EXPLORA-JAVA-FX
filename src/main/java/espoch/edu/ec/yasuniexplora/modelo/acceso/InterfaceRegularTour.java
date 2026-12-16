package espoch.edu.ec.yasuniexplora.modelo.acceso;

import espoch.edu.ec.yasuniexplora.modelo.objeto.InterpretiveTour;
import espoch.edu.ec.yasuniexplora.modelo.objeto.RegularTour;
import espoch.edu.ec.yasuniexplora.modelo.objeto.Tour;


public interface InterfaceRegularTour {
    public float totalTime(RegularTour regularTour, InterpretiveTour interpretiveTour);

    public float distance(Tour regularTour);

    public float simulate(Tour regularTour);

    public float changeFactor(Tour regularTour);

    public float ajustedTime(Tour regularTour);

    public String closedTrail(Tour regularTour);
}
