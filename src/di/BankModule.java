package di;

import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import notifiers.ConsoleNotifier;
import notifiers.Notifier;
import people.OwnerService;

public class BankModule extends AbstractModule {

    @Override
    protected void configure(){
        bind(Notifier.class).to(ConsoleNotifier.class).in(Singleton.class);

    }
}
