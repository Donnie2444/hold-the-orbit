package holdtheorbit.tests;

import holdtheorbit.exceptions.AssetLoadException;
import holdtheorbit.exceptions.GameException;
import holdtheorbit.util.ResourceLoader;

public class ResourceLoaderTest extends TestCase {

    @Override
    public String getName() {
        return "A missing image throws our own checked exception";
    }

    @Override
    protected void run() {
        boolean thrown = false;
        try {
            ResourceLoader.loadImage("resources/does-not-exist.png");
        } catch (AssetLoadException e) {
            thrown = true;
            check(e instanceof GameException, "AssetLoadException is a GameException");
            check(e.getMessage().contains("does-not-exist.png"), "the message names the file");
        }
        check(thrown, "loadImage throws AssetLoadException for a missing file");
    }
}
