package espoch.edu.ec.yasuniexplora.modelo.data;

import espoch.edu.ec.yasuniexplora.modelo.acceso.InterfaceInterpretiveTour;
import espoch.edu.ec.yasuniexplora.modelo.objeto.InterpretiveTour;
import espoch.edu.ec.yasuniexplora.modelo.objeto.RegularTour;
import espoch.edu.ec.yasuniexplora.modelo.objeto.Tour;
import espoch.edu.ec.yasuniexplora.modelo.objeto.Trail;


public class InterpretiveTours extends Tours implements InterfaceInterpretiveTour {

    @Override
    public float totalTime(RegularTour regularTour, InterpretiveTour interpretiveTour) {
        float result = 0.0f;
        Trail[] trail = interpretiveTour.getTrail();
        for (int i = 0; i < trail.length; i++) {
            if (trail[i].isStateTrail() == true) {
                result += trail[i].getTime();
            }
        }
        return result + interpretiveTour.getAddTime();
    }

    @Override
    public float distance(Tour interpretiveTour) {
        return super.distance(interpretiveTour);
    }

    @Override
    public float simulate(Tour interpretiveTour) {
        return super.simulate(interpretiveTour);
    }

    @Override
    public float changeFactor(Tour interpretiveTour) {
        return super.changeFactor(interpretiveTour);
    }

    @Override
    public float ajustedTime(Tour interpretiveTour) {
        return ajustedTime(interpretiveTour);
    }

    @Override
    public String closedTrail(Tour interpretiveTour) {
        return super.closedTrail(interpretiveTour);
    }

}
