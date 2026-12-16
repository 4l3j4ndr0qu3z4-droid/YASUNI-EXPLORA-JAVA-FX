package espoch.edu.ec.yasuniexplora.modelo.acceso;

import espoch.edu.ec.yasuniexplora.modelo.objeto.InterpretiveTour;
import espoch.edu.ec.yasuniexplora.modelo.objeto.RegularTour;
import espoch.edu.ec.yasuniexplora.modelo.objeto.Tour;


public interface InterfaceInterpretiveTour {

    public float totalTime(RegularTour regularTour, InterpretiveTour interpretiveTour);

    public float distance(Tour intepretiveTour);

    public float simulate(Tour interpretiveTour);

    public float changeFactor(Tour interpretiveTour);

    public float ajustedTime(Tour interpretiveTour);

    public String closedTrail(Tour interpretiveTour);
}
