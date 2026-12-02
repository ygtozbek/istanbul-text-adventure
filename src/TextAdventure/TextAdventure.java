package TextAdventure;

/**
 *
 * @author yigitozbek
 */
public class TextAdventure {

    public static void main(String[] args) {

        Item simit = new Item("Simit", "A fresh sesame simit. Seagulls love these.");

        Item doner = new Item("Doner", "A warm chicken doner wrap. Smells amazing!!!");

        Item istanbulkart = new Item("Istanbulkart", "Your Istanbulkart. Still has some balance on it.");

        Creature seagull = new Creature("Seagull", "A huge angry seagull is blocking the bridge.", "You throw the simit. The seagull grabs it and flies away!!");
        seagull.setItemToDestroy(simit);

        Creature dog = new Creature("Street Dog", "A big street dog is growling at you.", "You give the doner to the dog. It wags its tail and lets you pass.");
        dog.setItemToDestroy(doner);

        Creature guard = new Creature("Ticket Guard", "A ticket guard stands at the turnstile.", "You tap your Istanbulkart. The guard waves you through.");
        guard.setItemToDestroy(istanbulkart);

        Room taksim = new Room("Taksim Square", "You are standing in Taksim Square. It is late and the streets are getting quiet.");

        Room istiklal = new Room("Istiklal Avenue", "A long crowded street full of shops and lights.");

        Room sideStreet = new Room("Side Street", "A narrow dead-end street. A small doner shop is still open.");

        Room galataTower = new Room("Galata Tower", "The old stone tower rises above you. The view of the city is beautiful.");

        Room karakoy = new Room("Karakoy", "You are near the sea. A simit seller is packing up his cart.");

        Room galataBridge = new Room("Galata Bridge", "A long bridge over the Golden Horn. Fishermen line the sides.");

        Room eminonu = new Room("Eminonu", "A busy square by the water. The ferry pier is close.");

        Room ferryPier = new Room("Ferry Pier", "The ferry to Kadikoy is waiting. Only a turnstile stands in your way.");

        Room ferry = new Room("Ferry", "You are on the ferry. Seagulls fly next to you as you cross the Bosphorus.");

        Room kadikoy = new Room("Kadikoy", "You made it to Kadikoy. Home is just around the corner!");

        Exit taksimToIstiklal = new Exit("Istiklal", "The entrance to Istiklal Avenue.", "You walk into Istiklal Avenue.");
        taksimToIstiklal.setDestination(istiklal);
        taksim.setExit1(taksimToIstiklal);

        Exit istiklalToTaksim = new Exit("Taksim", "The way back to Taksim Square.", "You walk back to Taksim Square.");
        istiklalToTaksim.setDestination(taksim);
        istiklal.setExit1(istiklalToTaksim);

        Exit istiklalToSide = new Exit("Alley", "A narrow side street.", "You turn into the side street.");
        istiklalToSide.setDestination(sideStreet);
        istiklal.setExit2(istiklalToSide);

        Exit sideToIstiklal = new Exit("Istiklal", "The way back to Istiklal Avenue.", "You walk back to Istiklal Avenue.");
        sideToIstiklal.setDestination(istiklal);
        sideStreet.setExit1(sideToIstiklal);

        Exit istiklalToTower = new Exit("Tower", "The road down to Galata Tower.", "You walk down the hill to Galata Tower.");
        istiklalToTower.setDestination(galataTower);
        istiklal.setExit3(istiklalToTower);

        Exit towerToIstiklal = new Exit("Istiklal", "The way back up to Istiklal Avenue.", "You climb back up to Istiklal Avenue.");
        towerToIstiklal.setDestination(istiklal);
        galataTower.setExit1(towerToIstiklal);

        Exit towerToKarakoy = new Exit("Karakoy", "Steep stairs down to Karakoy.", "You go down the steep stairs to Karakoy.");
        towerToKarakoy.setDestination(karakoy);
        galataTower.setExit2(towerToKarakoy);

        Exit karakoyToTower = new Exit("Tower", "The stairs up to Galata Tower.", "You climb back up to Galata Tower.");
        karakoyToTower.setDestination(galataTower);
        karakoy.setExit1(karakoyToTower);

        Exit karakoyToBridge = new Exit("Bridge", "The entrance to Galata Bridge.", "You step onto Galata Bridge.");
        karakoyToBridge.setDestination(galataBridge);
        karakoy.setExit2(karakoyToBridge);

        Exit bridgeToKarakoy = new Exit("Karakoy", "The way back to Karakoy.", "You walk back to Karakoy.");
        bridgeToKarakoy.setDestination(karakoy);
        galataBridge.setExit1(bridgeToKarakoy);

        Exit bridgeToEminonu = new Exit("Eminonu", "The other side of the bridge.", "You cross the bridge to Eminonu.");
        bridgeToEminonu.setDestination(eminonu);
        bridgeToEminonu.setCreatureBlocks(true);
        galataBridge.setExit2(bridgeToEminonu);

        Exit eminonuToPier = new Exit("Pier", "The ferry pier.", "You walk to the ferry pier.");
        eminonuToPier.setDestination(ferryPier);
        eminonuToPier.setCreatureBlocks(true);
        eminonu.setExit1(eminonuToPier);

        Exit pierToFerry = new Exit("Ferry", "The ferry to Kadikoy.", "You board the ferry.");
        pierToFerry.setDestination(ferry);
        pierToFerry.setCreatureBlocks(true);
        ferryPier.setExit1(pierToFerry);

        Exit ferryToKadikoy = new Exit("Kadikoy", "The Kadikoy pier.", "The ferry arrives and you step off in Kadikoy.");
        ferryToKadikoy.setDestination(kadikoy);
        ferry.setExit1(ferryToKadikoy);

        taksim.setItem(istanbulkart);
        sideStreet.setItem(doner);
        karakoy.setItem(simit);

        galataBridge.setCreature(seagull);
        eminonu.setCreature(dog);
        ferryPier.setCreature(guard);

        World world = new World(taksim, kadikoy);
        Player player = new Player("Yigit", "A tired student trying to get home.");

        Game game = new Game(world, player);
        game.setStartText("It is 2 AM in Taksim. The last metro is gone. You need to get home to Kadiköy. Type help to see the commands.");
        game.setVictoryText("You open the door of your home in Kadikoy. You made it. Time to sleep!");
        game.start();

    }

}
