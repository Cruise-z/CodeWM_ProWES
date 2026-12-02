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
        assertEquals(500L, player.getPositionMs()); // Position doesn't change

        // Stop
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testSeekClampBounds() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("1", "Demo Track 1", 2000));
        Main.Player player = new Main.Player(playlist);
        player.play();

        // Seek past bounds
        player.seek(2500);
        assertEquals(2000L, player.getPositionMs());

        // Seek negative
        player.seek(-500);
        assertEquals(0L, player.getPositionMs());

        // Valid seek
        player.seek(500);
        assertEquals(500L, player.getPositionMs());
    }

    @Test
    public void testNextPreviousNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("2", "Demo Track 2", 3000));
        Main.Player player = new Main.Player(playlist);
        player.play();

        // Initial track index
        assertEquals(0, player.getCurrentIndex());

        // Next track
        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());

        // Previous track
        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());

        // Previous at start
        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());

        // Last track
        player.next();
        player.next();
        assertFalse(player.next()); // No more tracks
        assertEquals(1, player.getCurrentIndex());

        // Last track navigation
        player.previous();
        player.previous();
        assertFalse(player.previous()); // No more previous
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeAndMute() {
        Main.Playlist playlist = new Main.Playlist();
        Main.Player player = new Main.Player(playlist);
        player.setVolume(50);

        // Initial volume check
        assertEquals(50, player.getVolume());

        // Mute
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Change volume while muted
        player.setVolume(25);
        assertEquals(25, player.getVolume()); // Change is stored
        assertEquals(0, player.getEffectiveVolume()); // But still muted

        // Unmute
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(25, player.getEffectiveVolume()); // Effective volume reflects volume
    }

    @Test
    public void testMainEntryDoesNotThrow() {
        // This tests that the main entrypoint runs without throwing
        Main.main(new String[]{});
    }
}