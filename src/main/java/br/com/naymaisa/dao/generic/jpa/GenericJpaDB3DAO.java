/**
 * 
 */
package br.com.naymaisa.dao.generic.jpa;

import java.io.Serializable;

import br.com.naymaisa.domain.jpa.Persistente;

/**
 * @author nayara.maisa
 *
 */
public abstract class GenericJpaDB3DAO<T extends Persistente, E extends Serializable>
		extends GenericJpaDAO<T, E> {

	public GenericJpaDB3DAO(Class<T> persistenteClass) {
		super(persistenteClass, "Mysql1");
	}

}
