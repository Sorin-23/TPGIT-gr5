package nintendo.test;

import nintendo.model.*;

public class Test {

	public static void main(String[] args) {
		
		Console c = new Console("Nintendo Switch");
		
		Jeu zelda = new Jeu("Zelda: Breath of the Wild", c);
        Jeu mario = new Jeu("Super Mario Odyssey", c);
        Jeu smash = new Jeu("Super Smash Bros Ultimate", c);
        Jeu pokemon = new Jeu("Pokémon Écarlate", c);
        Jeu splatoon = new Jeu("Splatoon 3", c);

        System.out.println(zelda);
        System.out.println(mario);
        System.out.println(smash);
        System.out.println(pokemon);
        System.out.println(splatoon);
	}

}
