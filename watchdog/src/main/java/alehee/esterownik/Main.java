package alehee.esterownik;

import alehee.esterownik.Services.Intefraces.IFurnaceConnector;
import alehee.esterownik.Services.eSterownikConnector;
import alehee.esterownik.Validators.EnvValidator;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello eSterownik!");

        if (!EnvValidator.validate()) {
            return;
        }

        IFurnaceConnector connector = eSterownikConnector.getInstance();

        System.out.println(connector.getResponse());
    }
}