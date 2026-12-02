import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testPlayerBasicOperations() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));

        Main.Player player = new Main.Player(playlist);

        // Initial state check
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());

        // Play operation
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick operation
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Pause operation
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Seek operation
        player.seek(750);
        assertEquals(750L, player.getPositionMs());

        // Next operation
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());

        // Previous operation
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());

        // Stop operation
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    void testPlayerSeekBounds() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        Main.Player player = new Main.Player(playlist);

        // Seek to negative position
        player.seek(-100);
        assertEquals(0L, player.getPositionMs());

        // Seek to position beyond track duration
        player.seek(2000);
        assertEquals(1000L, player.getPositionMs());
    }

    @Test
    void testPlayerVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        Main.Player player = new Main.Player(playlist);

        // Set volume within range
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Set volume below minimum
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Set volume above maximum
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Mute operation
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute operation
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    void testMainEntryPoint() {
        // Call the main method to ensure it runs without errors
        Main.main(new String[]{});
    }
}