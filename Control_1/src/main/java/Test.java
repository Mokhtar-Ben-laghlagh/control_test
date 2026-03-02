import ma.projet.entities.Assurance;
import ma.projet.entities.Client;
import ma.projet.entities.Contrat;
import ma.projet.service.AssuranceService;
import ma.projet.service.ClientService;
import ma.projet.service.ContratService;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class Test {
    public static void main(String[] args) throws ParseException {
        AssuranceService as = new AssuranceService();
        ClientService cs = new ClientService();
        ContratService cos = new ContratService();

        Assurance a1 = new Assurance("DF45" , "MIDO" , "NOR" , "066666666");
        as.create(a1);


        Client c1  = new Client("AY19942" , "ben" , "mokhtar" , "email@exemple.com" , "077777777" );
                cs.create(c1);
                

    }
}
