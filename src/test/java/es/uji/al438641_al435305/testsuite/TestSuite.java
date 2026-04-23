package es.uji.al438641_al435305.testsuite;

import org.junit.platform.suite.api.IncludeClassNamePatterns;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

@Suite
@SuiteDisplayName("Lanzar todos los tests")
@SelectPackages({
        "es.uji.al438641_al435305.machinelearning",
        "es.uji.al438641_al435305.procesar_datos",
        "es.uji.al438641_al435305.caracteristicas",
        "es.uji.al438641_al435305.reader"
})
@IncludeClassNamePatterns(".*Test")
public class TestSuite {
}
