package espoch.edu.ec.yasuniexplora.modelo.acceso;

import espoch.edu.ec.yasuniexplora.modelo.objeto.Assignment;



public interface InterfaceAssignment {

    public boolean validate(Assignment assignment);

    public boolean orderRute(Assignment assignment);
}
