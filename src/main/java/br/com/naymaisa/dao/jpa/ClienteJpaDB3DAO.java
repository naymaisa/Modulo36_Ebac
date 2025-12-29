/**
 * 
 */
package br.com.naymaisa.dao.jpa;

import br.com.naymaisa.dao.generic.jpa.GenericJpaDB3DAO;
import br.com.naymaisa.domain.jpa.ClienteJpa2;

/**
 * @author nayara.maisa
 *
 */
public class ClienteJpaDB3DAO extends GenericJpaDB3DAO<ClienteJpa2, Long> implements IClienteJpaDAO<ClienteJpa2> {

	public ClienteJpaDB3DAO() {
		super(ClienteJpa2.class);
	}

}
