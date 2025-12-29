/**
 * 
 */
package br.com.naymaisa.dao.jpa;

import br.com.naymaisa.dao.generic.jpa.GenericJpaDB2DAO;
import br.com.naymaisa.domain.jpa.ClienteJpa;

/**
 * @author nayara.maisa
 *
 */
public class ClienteJpaDB2DAO extends GenericJpaDB2DAO<ClienteJpa, Long> implements IClienteJpaDAO<ClienteJpa> {

	public ClienteJpaDB2DAO() {
		super(ClienteJpa.class);
	}

}
