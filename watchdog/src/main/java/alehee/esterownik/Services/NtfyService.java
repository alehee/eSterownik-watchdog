package alehee.esterownik.Services;

import alehee.esterownik.Services.Intefraces.INotifier;

public class NtfyService implements INotifier {

    @Override
    public void notify(String message) {
        System.out.println(message);
    }
}
