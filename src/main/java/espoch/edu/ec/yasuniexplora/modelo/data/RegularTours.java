package espoch.edu.ec.yasuniexplora.modelo.data;

import espoch.edu.ec.yasuniexplora.modelo.acceso.InterfaceRegularTour;
import espoch.edu.ec.yasuniexplora.modelo.objeto.InterpretiveTour;
import espoch.edu.ec.yasuniexplora.modelo.objeto.RegularTour;
import espoch.edu.ec.yasuniexplora.modelo.objeto.Tour;
import espoch.edu.ec.yasuniexplora.modelo.objeto.Trail;



public class RegularTours extends Tours implements InterfaceRegularTour {

    @Override
    public float totalTime(RegularTour regularTour, InterpretiveTour interpretiveTour) {
        float result = 0.0f;
        Trail[] trail = regularTour.getTrail();
        for (int i = 0; i < trail.length; i++) {
            if (trail[i].isStateTrail() == true) {
                result += trail[i].getTime();
            }
        }
        return result;
    }

    @Override
    public float distance(Tour regularTour) {
        return super.distance(regularTour);
    }

    @Override
    public float simulate(Tour regularTour) {
        return super.simulate(regularTour);
    }

    @Override
    public float changeFactor(Tour regularTour) {
        return super.changeFactor(regularTour);
    }

    @Override
    public float ajustedTime(Tour regularTour) {
        return super.ajustedTime(regularTour);
    }

    @Override
    public String closedTrail(Tour regularTour) {
        return "";
    }

}
