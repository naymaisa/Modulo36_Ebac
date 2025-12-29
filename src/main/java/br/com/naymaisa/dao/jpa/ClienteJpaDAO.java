/**
 * 
 */
package br.com.naymaisa.dao.jpa;

import br.com.naymaisa.dao.generic.jpa.GenericJpaDB1DAO;
import br.com.naymaisa.domain.jpa.ClienteJpa;

/**
 * @author nayara.maisa
 *
 */
public class ClienteJpaDAO extends GenericJpaDB1DAO<ClienteJpa, Long> implements IClienteJpaDAO<ClienteJpa> {

	public ClienteJpaDAO() {
		super(ClienteJpa.class);
	}

}
