package StepDefinition;

import com.parthenon.BaseClass;
import io.cucumber.java.AfterAll;
import io.cucumber.java.BeforeAll;

import java.io.IOException;

public class Hooks extends BaseClass {
    @BeforeAll
    public static void setup() throws IOException {
        initializeDriver();
    }

    //@AfterAll
    public static void quit() {
        closeDriver();
    }
}
