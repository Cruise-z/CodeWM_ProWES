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
        assertEquals(500L, player.getPositionMs());

        // Tick past end of track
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
        player.seek(500L);
        assertEquals(500L, player.getPositionMs());

        // Seek out of upper bounds
        player.seek(2000L);
        assertEquals(1000L, player.getPositionMs());

        // Seek out of lower bounds
        player.seek(-100L);
        assertEquals(0L, player.getPositionMs());

        // Next track
        player.next();
        assertNotNull(player.getCurrentTrack());
        assertEquals(2, player.getCurrentIndex());
        assertEquals(2000L, player.getDurationMs());

        // Previous track
        player.previous();
        assertNotNull(player.getCurrentTrack());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(1000L, player.getDurationMs());

        // Attempt to go previous when already on first track
        player.previous();
        assertNotNull(player.getCurrentTrack());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.Player player = new Main.Player(playlist);

        // Initial volume
        assertEquals(50, player.getVolume());

        // Set valid volume
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Set too high volume
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Set too low volume
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Mute
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume()); // Assuming default volume was 50 before muting

        // Mute again and set volume
        player.mute();
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute and verify effective volume
        player.unmute();
        assertEquals(50, player.getEffectiveVolume());
    }
}