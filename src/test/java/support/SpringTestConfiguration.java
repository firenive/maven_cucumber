package support;

import io.cucumber.spring.ScenarioScope;
import nicebank.CashSlot;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.ScopedProxyMode;

@Configuration
public class SpringTestConfiguration {

    @Bean
    @ScenarioScope(proxyMode = ScopedProxyMode.NO)
    public TestDatabase testDatabase() {
        return new TestDatabase();
    }

    @Bean
    @ScenarioScope(proxyMode = ScopedProxyMode.NO)
    public TestCashSlot cashSlot() {
        return new TestCashSlot();
    }

    @Bean
    @ScenarioScope(proxyMode = ScopedProxyMode.NO)
    public TestAccount testAccount(TestDatabase database) {
        return new TestAccount(database);
    }

    @Bean(destroyMethod = "quit")
    @Lazy
    public MyWebDriver myWebDriver() {
        return new MyWebDriver();
    }

    @Bean
    @ScenarioScope(proxyMode = ScopedProxyMode.NO)
    public AtmInterface atmInterface(@Lazy MyWebDriver webDriver, CashSlot cashSlot) {
        return AtmInterfaceFactory.createAtmInterface(webDriver, cashSlot);
    }
}
