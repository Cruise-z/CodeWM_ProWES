import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testPlayerPlayPauseStopTick() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Track One", 2000));
        Main.Player player = new Main.Player(playlist);

        // Initial state
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());

        // Play and tick
        player.play();
        assertEquals(Main.Player.State.PLAYING, player.getState());
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Pause
        player.pause();
        assertEquals(Main.Player.State.PAUSED, player.getState());
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Stop
        player.stop();
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    void testPlayerSeek() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Track One", 2000));
        Main.Player player = new Main.Player(playlist);
        player.play();

        // Valid seek
        player.seek(500);
        assertEquals(500L, player.getPositionMs());

        // Seek out of bounds (lower)
        player.seek(-100);
        assertEquals(0L, player.getPositionMs());

        // Seek out of bounds (upper)
        player.seek(2500);
        assertEquals(2000L, player.getPositionMs());
    }

    @Test
    void testPlayerNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Track One", 2000));
        playlist.add(new Main.MediaTrack("track2", "Track Two", 3000));
        Main.Player player = new Main.Player(playlist);
        player.play();

        // Next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());

        // Previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());

        // Previous at start
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());

        // Last next (out of bounds)
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(2, player.getCurrentIndex());
    }

    @Test
    void testPlayerVolumeAndMute() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Track One", 2000));
        Main.Player player = new Main.Player(playlist);

        // Initial volume
        assertEquals(50, player.getVolume());

        // Set valid volume
        player.setVolume(70);
        assertEquals(70, player.getVolume());

        // Set volume out of bounds (lower)
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Set volume out of bounds (upper)
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Mute
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Mute again and check effective volume
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
    }

    @Test
    void testPlayerEndOfTrack() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Track One", 2000));
        Main.Player player = new Main.Player(playlist);
        player.play();

        // Tick to end of track
        player.tick(2500);
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(2000L, player.getPositionMs());

        // Try playing after end of track
        player.play();
        player.tick(500);
        assertEquals(Main.Player.State.PLAYING, player.getState());
        assertEquals(500L, player.getPositionMs());
    }

    @Test
    void testMainMainEntry() {
        // This test ensures that Main.main() can run without errors.
        Main.main(new String[]{});
    }
}