import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainBootstrap() {
        // This test ensures that the main method runs without errors.
        Main.main(new String[]{});
    }

    @Test
    public void testPlayerStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo", 1000));
        Main.Player player = new Main.Player(playlist);

        // Initial state
        assertEquals(Main.Player.State.STOPPED, player.getState());

        // Play and tick
        player.play();
        assertEquals(Main.Player.State.PLAYING, player.getState());
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Tick beyond duration and stop automatically
        player.tick(501);
        assertEquals(Main.Player.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo", 1000));
        Main.Player player = new Main.Player(playlist);

        // Add second track
        playlist.add(new Main.MediaTrack("t2", "Demo 2", 2000));

        // Initial state
        player.play();

        // Seek within bounds
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek out of upper bounds clamps to duration
        player.seek(2500);
        assertEquals(1000, player.getPositionMs());

        // Seek out of lower bounds clamps to zero
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        // Move to next track
        player.next();
        assertNotNull(player.getCurrentTrack());
        assertEquals(2, player.getDurationMs());
        assertEquals(0, player.getPositionMs());

        // Try to move to previous track
        player.previous();
        assertNotNull(player.getCurrentTrack());
        assertEquals(1, player.getDurationMs());
        assertEquals(0, player.getPositionMs());

        // Attempt to go previous when already on first track
        assertFalse(player.previous());
    }

    @Test
    public void testVolumeAndMute() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo", 1000));
        Main.Player player = new Main.Player(playlist);

        // Initial volume
        assertEquals(50, player.getVolume());

        // Set valid volume
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Set too high volume clamps to 100
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Set too low volume clamps to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Mute and unmute
        player.unmute();
        player.setVolume(50);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}