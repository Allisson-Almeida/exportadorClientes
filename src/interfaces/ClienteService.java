package interfaces;

import entities.Cliente;

public interface ClienteService {

    /*
        Método Abstrato

                Todo método dentro de uma interface é publico, logo,
                  não é obrigatório declarar public

     */

    void exportar(Cliente cliente) throws Exception;



}
