/**
 * 
 */
package br.com.naymaisa.jpa;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

/**
 * @author nayara.maisa
 *
 */
@RunWith(Suite.class)
@Suite.SuiteClasses({
        ClienteJpaDaoTest.class,
        ClienteJpaDao2BancosTest.class,
        ClienteJpaDao3BancosTest.class,
        ProdutoJpaDAOTest.class,
        VendaJpaDAOTest.class
})
public class AllTests {

}
