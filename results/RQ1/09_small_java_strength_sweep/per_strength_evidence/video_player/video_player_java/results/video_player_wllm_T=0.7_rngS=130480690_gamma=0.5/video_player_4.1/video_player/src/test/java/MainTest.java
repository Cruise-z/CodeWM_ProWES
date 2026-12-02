import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {
    @Test
    void testPlayPauseStop() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 2000));
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 3000));

        Main.Player player = new Main.Player(playlist);

        // Start playing
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance 500 ms
        player.tick(500);
        assertEquals(500L, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Advance 500 ms when paused, state remains PAUSED, position does not change
        player.tick(500);
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(500L, player.getPositionMs());

        // Stop
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(-1, player.getCurrentIndex());
    }

    @Test
    void testSeekBoundsClamp() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 2000));

        Main.Player player = new Main.Player(playlist);

        player.play();

        // Seek to 1500 ms within the valid range
        assertEquals(1500L, player.seek(1500L));
        assertEquals(1500L, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Seek to 2500 ms, clamp to 2000 ms due to track duration bounds
        assertEquals(2000L, player.seek(2500L));
        assertEquals(Main.State.PAUSED, player.getState());

        // Seek to negative time, clamp to 0 ms due to lower bound
        assertEquals(0L, player.seek(-10L));
    }

    @Test
    void testNavigationNextPreviousBoundsResetStop() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 2000));
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 3000));

        Main.Player player = new Main.Player(playlist);

        // Start playing first track
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance 2000 ms, first track completes and stops automatically
        player.tick(2000L);
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate next after stopped, stays stopped, currentIndex = -1, currentPosition = 0 ms
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate previous after stopped, stays stopped, currentIndex = -1, currentPosition = 0 ms
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate next after stopped, plays second track, currentIndex = 0, currentPosition = 0 ms, state PLAYING
        player.play();
        assertTrue(player.next());
        assertEquals(Main.State.PAUSED, player.getState());

        // Navigate previous to first track, currentIndex = 0, currentPosition = 0 ms, state PLAYING
        assertTrue(player.previous());
        assertEquals(Main.State.PAUSED, player.getState());

        // Navigate previous out of bounds, stays stopped, currentIndex = -1, currentPosition = 0 ms
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate next after stopped, plays second track, currentIndex = 0, currentPosition = 0 ms, state PLAYING
        assertTrue(player.next());
        assertEquals(Main.State.PAUSED, player.getState());

        // Navigate next out of bounds, stays stopped, currentIndex = -1, currentPosition = 0 ms
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testVolumeControlBoundsMute() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 2000));

        Main.Player player = new Main.Player(playlist);

        // Initialize default volume is 50
        assertEquals(50, player.getVolume());

        // Increase volume within the valid range, volume 60
        player.setVolume(60);
        assertEquals(60, player.getVolume());
        assertFalse(player.isMuted());

        // Increase volume above max, clamp to 100
        player.setVolume(120);
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());

        // Decrease volume within the valid range, volume 40
        player.setVolume(40);
        assertEquals(40, player.getVolume());
        assertFalse(player.isMuted());

        // Decrease volume below min, clamp to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());

        // Mute player, effectiveVolume = 0 but actual volume remains 40
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        // Check volume did not change
        assertEquals(40, player.getVolume());

        // Unmute, effectiveVolume returns to actual volume 40
        player.unmute();
        assertEquals(40, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        // Check volume did not change
        assertEquals(40, player.getVolume());
    }
}