import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testPlayPauseStop() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        Main.Player player = new Main.Player(playlist);

        // Start playing
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance 500 ms
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Pause
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Advance 200 ms when paused, position should remain unchanged
        player.tick(200);
        assertEquals(500L, player.getPositionMs());

        // Stop
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testSeekBoundsClamping() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        Main.Player player = new Main.Player(playlist);

        player.play();

        // Seek to negative position, clamp to 0
        player.seek(-100);
        assertEquals(0L, player.getPositionMs());

        // Seek to position beyond track duration, clamp to track duration
        player.seek(2000);
        assertEquals(1000L, player.getPositionMs());
    }

    @Test
    public void testNavigationNextPrevious() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));

        Main.Player player = new Main.Player(playlist);

        // Start with no track
        assertNull(player.getCurrentTrack());
        assertEquals(-1, player.getCurrentIndex());

        // Play first track
        player.play();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.PLAYING, player.getState());

        // Move to next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move back to first track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());

        // Cannot go previous when already at first track
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());

        // Cannot go next when already at last track
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        Main.Player player = new Main.Player(playlist);

        // Initial default volume
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Set valid volume
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Mute player, effective volume becomes 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute player, effective volume returns to actual volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Set invalid volume below minimum, clamps to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Set invalid volume above maximum, clamps to 100
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
    }
}