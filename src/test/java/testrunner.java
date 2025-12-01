import org.junit.runner.RunWith;

import com.intuit.karate.junit4.Karate;

import io.cucumber.junit.CucumberOptions;

@RunWith(Karate.class)
@CucumberOptions(glue = "stepdefintion", tags="@postMethod")
public class testrunner {

}
