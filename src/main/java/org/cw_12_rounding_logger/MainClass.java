package org.cw_12_rounding_logger;

import org.apache.log4j.Logger;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class MainClass {
    public static void main(String[] args) {
        Double var = 435.145;
        System.out.println("Var = " + var);

        BigDecimal bigDecimal = BigDecimal.valueOf(var);
        System.out.println(bigDecimal.setScale(2, RoundingMode.valueOf(4)));
        System.out.println(bigDecimal.setScale(2, RoundingMode.valueOf(5)));

//        1. .jar
//        2. .properties
//        3. [ Class ]

//        user -> .m2

        Logger logger = Logger.getLogger("MainClass");

        logger.info("  Just info  ");
        logger.debug("  Debug info  ");
        logger.error("  Info about error  ");


//        debug
//        info
//        error

    }
}
