/**
 * 
 */
package br.com.naymaisa.dao.jpa;

import br.com.naymaisa.dao.generic.jpa.IGenericJapDAO;
import br.com.naymaisa.domain.jpa.Persistente;

/**
 * @author nayara.maisa
 *
 */
public interface IClienteJpaDAO<T extends Persistente> extends IGenericJapDAO<T, Long> {

}
