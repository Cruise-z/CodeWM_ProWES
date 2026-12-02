import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testPlayerStateMachine() {
        // Create playlist and add media tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 1500));

        // Create player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Initial state check
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());

        // Play the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getPositionMs());

        // Advance the player by 500ms
        player.tick(500);
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(500, player.getPositionMs());

        // Auto-STOPPED at end-of-track
        player.tick(1000);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigation() {
        // Create playlist and add media tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 1500));

        // Create player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Play the player
        player.play();

        // Seek within track
        assertEquals(0, player.seek(500));
        assertEquals(500, player.getPositionMs());

        // Seek beyond track end clamps to duration
        assertEquals(1000, player.seek(1200));
        assertEquals(1000, player.getPositionMs());

        // Advance to end-of-track
        player.tick(1000);

        // Next track
        assertTrue(player.next());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals("t2", player.getCurrentTrack().getTitle());

        // Previous track
        assertTrue(player.previous());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals("t1", player.getCurrentTrack().getTitle());

        // Attempt to go previous beyond bounds does nothing
        assertFalse(player.previous());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals("t1", player.getCurrentTrack().getTitle());
    }

    @Test
    void testVolumeControl() {
        // Create playlist and add media tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        // Create player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Check initial volume settings
        assertEquals(50, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Mute player, effective volume should be 0
        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute player, effective volume should match current volume
        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume within range
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume below range
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Set volume above range
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }

    @Test
    void testMainBootstrap() {
        // Call main method
        Main.main(new String[]{});

        // Since main is deterministic and does not return anything,
        // we can only assume that no exceptions were thrown and it returned cleanly.
        // This test checks for any unexpected behavior during startup.
        // Additional assertions would require additional API exposure from Main.
        assertTrue(true); // Placeholder to indicate test passed
    }
}