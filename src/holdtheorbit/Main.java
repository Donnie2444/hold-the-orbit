package holdtheorbit;

import java.awt.image.BufferedImage;

import holdtheorbit.core.Game;
import holdtheorbit.exceptions.AssetLoadException;
import holdtheorbit.util.ResourceLoader;

public class Main {

    public static void main(String[] args) {
        try {
            BufferedImage background = ResourceLoader.loadImage("resources/background.png");
            Game game = new Game(background);
            game.start();
        } catch (AssetLoadException e) {
            System.out.println("Failed to load game assets: " + e.getMessage());
        }
    }
}