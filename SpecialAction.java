/*
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group's, and only our group's, work.

Jordan Mantel, Darsh Singh, Iremide Omoniyi, Yusuke Ho
12/7/2026
*/
import java.util.ArrayList;
import java.util.Random;
import javax.swing.JOptionPane;

// AI Agent: Gemini | How: Generated EffectType switch dispatch and GameManager state hooks | Why: Needed special action card effects | Changes: Integrated board repainting, envelope peeks, and added getter/setter
public class SpecialAction extends ClueCard {

    public enum EffectType {
        ALL_REVEAL,
        SHOW_LEFT,
        ENVELOPE_PEEK,
        EXTRA_TURN,
        TELEPORT_ROOM,
        PLUS_SIX,
        DIRECT_INTERROGATION
    }

    private EffectType effectType;

    public SpecialAction(String name, String description, EffectType effectType) {
        super(name, "Action", description);
        this.effectType = effectType;
    }

    public EffectType getEffectType() {
        return effectType;
    }

    public void setEffectType(EffectType effectType) {
        this.effectType = effectType;
    }

    @Override
    public void performEffect() {
        Player current = GameManager.getCurrentPlayer();
        ArrayList<Player> players = Main.getPlayers();
        Random rand = new Random();

        JOptionPane.showMessageDialog(null,
            "Special Action: " + getName() + "\n\n" + getDescription(),
            getName(), JOptionPane.INFORMATION_MESSAGE);

        switch (effectType) {
            case ALL_REVEAL -> {
                System.out.println("\n--- ALL PLAYERS REVEAL 1 CARD ---");
                for (Player p : players) {
                    if (!p.isPlaying() || p.getCards().isEmpty()) continue;
                    ClueCard shown = p.getCards().get(rand.nextInt(p.getCards().size()));
                    System.out.println(p.getName() + " reveals: " + shown.getName());
                }
            }

            case SHOW_LEFT -> {
                System.out.println("\n--- PASS & PEEK LEFT ---");
                for (int i = 0; i < players.size(); i++) {
                    Player sender = players.get(i);
                    if (!sender.isPlaying() || sender.getCards().isEmpty()) continue;
                    Player receiver = players.get((i + 1) % players.size());
                    ClueCard peeked = sender.getCards().get(rand.nextInt(sender.getCards().size()));
                    System.out.println(sender.getName() + " quietly shows [" + peeked.getName() + "] to " + receiver.getName());
                }
            }

            case ENVELOPE_PEEK -> {
                String[] envelope = {GameManager.suspect, GameManager.weapon, GameManager.room};
                String[] labels = {"Suspect", "Weapon", "Room"};
                int pick = rand.nextInt(3);
                JOptionPane.showMessageDialog(null,
                    "Confidential Envelope Peek (" + labels[pick] + "):\n" + envelope[pick],
                    "Secret Evidence", JOptionPane.INFORMATION_MESSAGE);
            }

            case EXTRA_TURN -> {
                System.out.println(current.getName() + " earned an EXTRA TURN!");
                GameManager.grantExtraTurn();
            }

            case TELEPORT_ROOM -> {
                String chosenRoom = (String) JOptionPane.showInputDialog(
                    null, "Choose a room to teleport into:", "Teleport",
                    JOptionPane.QUESTION_MESSAGE, null, GameManager.ROOMS, GameManager.ROOMS[0]
                );
                if (chosenRoom != null) {
                    GameManager.teleportPlayerToRoom(current, chosenRoom);
                    Main.getBoardPanel().repaint();
                    System.out.println(current.getName() + " teleported to the " + chosenRoom + "!");
                }
            }

            case PLUS_SIX -> {
                System.out.println(current.getName() + " gets +6 bonus movement spaces!");
                GameManager.addBonusSteps(6);
            }

            case DIRECT_INTERROGATION -> {
                String targetCard = (String) JOptionPane.showInputDialog(
                    null, "Name any Suspect, Weapon, or Room card to search for:",
                    "Direct Interrogation", JOptionPane.QUESTION_MESSAGE
                );
                if (targetCard != null && !targetCard.isBlank()) {
                    boolean found = false;
                    for (Player p : players) {
                        if (p.equals(current)) continue;
                        for (ClueCard c : p.getCards()) {
                            if (c.getName().equalsIgnoreCase(targetCard.trim())) {
                                JOptionPane.showMessageDialog(null,
                                    p.getName() + " is holding: " + c.getName(),
                                    "Card Found!", JOptionPane.INFORMATION_MESSAGE);
                                found = true;
                                break;
                            }
                        }
                        if (found) break;
                    }
                    if (!found) {
                        JOptionPane.showMessageDialog(null,
                            "Nobody is holding \"" + targetCard + "\" (it may be in the envelope!).",
                            "No Match", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            }
        }
    }
}