import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testPlayerPlayPauseStop() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("1", "Demo Track 1", 2000));
        Main.Player player = new Main.Player(playlist);

        // Initial state check
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());

        // Play
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Pause
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Stop
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testPlayerSeek() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("1", "Demo Track 1", 2000));
        Main.Player player = new Main.Player(playlist);
        player.play();

        // Seek clamping
        player.seek(-100);
        assertEquals(0L, player.getPositionMs());

        player.seek(2100);
        assertEquals(2000L, player.getPositionMs());

        // Valid seek
        player.seek(500);
        assertEquals(500L, player.getPositionMs());
    }

    @Test
    public void testPlayerNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("2", "Demo Track 2", 3000));
        Main.Player player = new Main.Player(playlist);

        // Initial state
        assertEquals(0, player.getCurrentIndex());
        assertNotNull(player.getCurrentTrack());

        // Next
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertNotNull(player.getCurrentTrack());

        // Attempt to go next beyond bounds
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());

        // Previous
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertNotNull(player.getCurrentTrack());

        // Attempt to go previous beyond bounds
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testPlayerVolumeAndMute() {
        Main.Playlist playlist = new Main.Playlist();
        Main.Player player = new Main.Player(playlist);

        // Initial volume and mute check
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Change volume
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Mute
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Clamp volume
        player.setVolume(200);
        assertEquals(100, player.getVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
    }

    @Test
    public void testMainEntry() {
        // This is a smoke test for the main entry. Ensure that it doesn't throw any exceptions.
        Main.main(new String[]{});
    }
}