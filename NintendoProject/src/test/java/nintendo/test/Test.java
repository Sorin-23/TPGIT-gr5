package nintendo.test;

import java.time.LocalDate;

import nintendo.model.*;

public class Test {

	public static void main(String[] args) {
		
		//Console c = new Console("Nintendo Switch",300.0,LocalDate.parse("2017-03-03"));
		Console c = new Salon("Nintendo Switch",300.0,LocalDate.parse("2017-03-03"));
		Adresse locNintendoStore = new Adresse("2","avenue de Tokyo","Tokyo");
		Boutique nintendoStore = new Boutique ("Nintendo Store",locNintendoStore);
		
		Jeu zelda = new Jeu("Zelda: Breath of the Wild", c, nintendoStore);
        Jeu mario = new Jeu("Super Mario Odyssey", c, nintendoStore);
        Jeu smash = new Jeu("Super Smash Bros Ultimate", c, nintendoStore);
        Jeu pokemon = new Jeu("Pokémon Écarlate", c, nintendoStore);
        Jeu splatoon = new Jeu("Splatoon 3", c, nintendoStore);

        System.out.println(zelda);
        System.out.println(mario);
        System.out.println(smash);
        System.out.println(pokemon);
        System.out.println(splatoon);
        
        Client client = new Client("Macarici", "Sorin");
        
        client.ajouterAchat(new Achat(zelda,LocalDate.of(2025, 10, 5), 59.99));
        client.ajouterAchat(new Achat(mario,LocalDate.of(2025, 10, 5), 49.99));
        client.ajouterAchat(new Achat(smash,LocalDate.now(), 69.99));

        System.out.println(client);
        
	}

	
	
	Client sorin = new Client ("Sorin","Macarici");
	Client jany = new Client ("Jany","Da Costa");

}
