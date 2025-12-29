package anotacao;

import java.lang.annotation.*;

/**
 * @author nayara.maisa
 */
@Documented
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface TipoChave {

    String value();
}
