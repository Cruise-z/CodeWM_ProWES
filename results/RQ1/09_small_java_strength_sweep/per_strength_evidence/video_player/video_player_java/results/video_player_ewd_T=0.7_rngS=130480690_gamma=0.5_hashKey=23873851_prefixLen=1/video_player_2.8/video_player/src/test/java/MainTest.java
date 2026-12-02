import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainBootstrap() {
        // This test checks that the main method runs without errors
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
        playlist.add(new Main.MediaTrack("t2", "Next Track", 2000));

        // Seek and clamp to bounds
        player.play();
        player.seek(-100);
        assertEquals(0, player.getPositionMs());
        player.seek(2500);
        assertEquals(1000, player.getPositionMs());

        // Navigate to next track
        player.next();
        assertNotNull(player.getCurrentTrack());
        assertEquals("t2", player.getCurrentTrack().getId());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.Player.State.PLAYING, player.getState());

        // Navigate to previous track
        player.previous();
        assertNotNull(player.getCurrentTrack());
        assertEquals("t1", player.getCurrentTrack().getId());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.Player.State.PLAYING, player.getState());

        // Try to go previous when already at start
        assertFalse(player.previous());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo", 1000));
        Main.Player player = new Main.Player(playlist);

        // Initial volume
        assertEquals(50, player.getVolume());

        // Set volume and clamp to bounds
        player.setVolume(101);
        assertEquals(100, player.getVolume());
        player.setVolume(-1);
        assertEquals(0, player.getVolume());

        // Mute and unmute
        player.setVolume(50);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}