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

        // Seek beyond the end of the track
        long seekResult = player.seek(1200);
        assertEquals(seekResult, player.getDurationMs());
        assertEquals(seekResult, 1000); // Duration of the first track

        // Seek to the beginning
        seekResult = player.seek(0);
        assertEquals(seekResult, player.getPositionMs());
        assertEquals(seekResult, 0);

        // Navigate to the next track
        assertTrue(player.next());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals("t2", player.getCurrentTrack().getTitle());

        // Navigate back to the previous track
        assertTrue(player.previous());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals("t1", player.getCurrentTrack().getTitle());
    }

    @Test
    void testVolumeControl() {
        // Create playlist and add media tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 1500));

        // Create player with the playlist
        Main.Player player = new Main.Player(playlist);
        assertEquals(50, player.getVolume()); // Default volume is 50%

        // Set volume within range
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Set volume below range
        player.setVolume(-5);
        assertEquals(0, player.getVolume()); // Clamped to 0%

        // Set volume above range
        player.setVolume(105);
        assertEquals(100, player.getVolume()); // Clamped to 100%

        // Mute and unmute
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // Effective volume is 0 when muted

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume()); // Effective volume is the actual volume when unmuted
    }

    @Test
    void testRuntimeWiring() {
        // Call Main.main which wires up the player, playlist, and media tracks
        Main.main(new String[]{});
        // Since the method is deterministic and does not have any assertions here, we implicitly trust the sequence diagram provided in the documentation
        // This test checks for any unexpected behaviors during the main call
    }
}