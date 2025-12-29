/**
 * 
 */
package br.com.naymaisa.dao.jpa;

import br.com.naymaisa.dao.generic.jpa.GenericJpaDB1DAO;
import br.com.naymaisa.domain.jpa.ProdutoJpa;

/**
 * @author nayara.maisa
 *
 */
public class ProdutoJpaDAO extends GenericJpaDB1DAO<ProdutoJpa, Long> implements IProdutoJpaDAO {

	public ProdutoJpaDAO() {
		super(ProdutoJpa.class);
	}

}
