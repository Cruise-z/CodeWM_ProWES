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

        // Auto-STOPPED at the end-of-track
        player.tick(1000); // Total 1500ms, duration of first track
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentTrack().getDurationMs()); // Should be second track
    }

    @Test
    void testSeekAndNavigation() {
        // Create playlist and add media tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 1500));

        // Create player with the playlist
        Main.Player player = new Main.Player(playlist);
        player.play();

        // Seek to 750ms
        assertEquals(750, player.seek(750));
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(750, player.getPositionMs());

        // Seek beyond the end of the track
        assertEquals(1000, player.seek(1200));
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentTrack().getDurationMs());

        // Go to the next track
        assertTrue(player.next());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals("t2", player.getCurrentTrack().getId());

        // Go to the previous track
        assertTrue(player.previous());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals("t1", player.getCurrentTrack().getId());

        // Try to go previous again (should fail)
        assertFalse(player.previous());

        // Try to go next to the last track and beyond
        assertTrue(player.next());
        assertTrue(player.next());
        assertFalse(player.next());
    }

    @Test
    void testVolumeControl() {
        // Create playlist and add media tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 1500));

        // Create player with the playlist
        Main.Player player = new Main.Player(playlist);
        assertEquals(50, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Mute player
        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute player
        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume below range
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Set volume within range
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume above range
        player.setVolume(120);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
    }

    @Test
    void testRuntimeWiring() {
        // Call Main.main to test runtime entrypoint
        Main.main(new String[]{});
        // This test checks for any exceptions or side effects, ensuring Main.main returns cleanly
    }
}