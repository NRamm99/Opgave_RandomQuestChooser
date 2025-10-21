import java.util.*;

public class Main {
    static int QUEST_AMOUNT = 3;

    public static void main(String[] args) {
        HashMap<String, ArrayList<Quest>> questMap = new HashMap<>();

        ArrayList<Quest> allQuests = createAllQuests();

        ArrayList<String> players = new ArrayList<>();
        players.add("Nichlas Ramm");
        players.add("Havre Hansen");

        assignRandomQuests(questMap, players, allQuests);

        clearConsole();
        printQuestLogs(questMap);
    }

    private static void printQuestLogs(HashMap<String, ArrayList<Quest>> questMap) {
        System.out.println("-------------------- QUEST LOGS --------------------");
        for (Map.Entry<String, ArrayList<Quest>> entry : questMap.entrySet()) {
            String playerName = entry.getKey();
            ArrayList<Quest> quests = entry.getValue();

            System.out.println(playerName + ":");
            for (Quest quest : quests) {
                System.out.println(" - " + quest.getTitle() + ": " + quest.getDescription());
            }
            System.out.println();
        }
    }

    private static void assignRandomQuests(HashMap<String, ArrayList<Quest>> questMap, ArrayList<String> players, ArrayList<Quest> allQuests) {
        Random random = new Random();

        for (String player : players) {
            Collections.shuffle(allQuests, random);


            ArrayList<Quest> playerQuest = new ArrayList<>();
            for (int n = 0; n < QUEST_AMOUNT; n++) {
                playerQuest.add(allQuests.get(n));
            }

            questMap.put(player, playerQuest);
        }
    }


    private static ArrayList<Quest> createAllQuests() {
        ArrayList<Quest> quests = new ArrayList<>();

        quests.add(new Quest("Find the Lost Sword", "Retrieve the sword from the ruins."));
        quests.add(new Quest("Defeat the Goblin King", "Eliminate the goblin leader in the mountains."));
        quests.add(new Quest("Collect Healing Herbs", "Gather 10 herbs from the forest."));
        quests.add(new Quest("Rescue the Villager", "Save the kidnapped villager from bandits."));
        quests.add(new Quest("Explore the Cave", "Map out the mysterious cave near the village."));
        quests.add(new Quest("Deliver the Message", "Bring a letter to the castle."));
        quests.add(new Quest("Hunt the Wolf Pack", "Eliminate wolves threatening the town."));
        quests.add(new Quest("Repair the Bridge", "Help rebuild the collapsed bridge."));
        quests.add(new Quest("Escort the Merchant", "Protect the merchant on his journey."));
        quests.add(new Quest("Mine for Crystals", "Collect 5 rare crystals from the mine."));
        quests.add(new Quest("Study the Ruins", "Investigate ancient inscriptions."));
        quests.add(new Quest("Defend the Village", "Repel the bandit attack."));
        quests.add(new Quest("Gather Food Supplies", "Find food for the hungry townsfolk."));
        quests.add(new Quest("Train with the Guard", "Learn combat skills from the captain."));
        quests.add(new Quest("Find the Missing Cat", "Locate the mayor’s lost pet."));
        quests.add(new Quest("Deliver Medicine", "Bring medicine to the healer."));
        quests.add(new Quest("Patrol the Forest", "Ensure the forest paths are safe."));
        quests.add(new Quest("Collect Firewood", "Gather wood for the blacksmith."));
        quests.add(new Quest("Investigate the Scream", "Find the source of a strange noise."));
        quests.add(new Quest("Defeat the Thieves", "Track down the stolen goods."));
        quests.add(new Quest("Build a Shelter", "Construct a temporary camp."));
        quests.add(new Quest("Gather Iron Ore", "Collect 10 pieces of iron."));
        quests.add(new Quest("Help the Farmer", "Assist in harvesting crops."));
        quests.add(new Quest("Retrieve the Amulet", "Recover the stolen amulet."));
        quests.add(new Quest("Study Magic Runes", "Learn from the wizard’s notes."));
        quests.add(new Quest("Collect Water Samples", "Analyze the river’s pollution."));
        quests.add(new Quest("Fix the Windmill", "Repair the old windmill."));
        quests.add(new Quest("Catch the Spy", "Uncover a traitor in the town."));
        quests.add(new Quest("Escort the Princess", "Ensure safe travel to the capital."));
        quests.add(new Quest("Calm the Spirits", "Help banish ghosts from the graveyard."));

        return quests;
    }

    private static void clearConsole() {
        for (int n = 0; n < 20; n++){
            System.out.println();
        }
    }
}