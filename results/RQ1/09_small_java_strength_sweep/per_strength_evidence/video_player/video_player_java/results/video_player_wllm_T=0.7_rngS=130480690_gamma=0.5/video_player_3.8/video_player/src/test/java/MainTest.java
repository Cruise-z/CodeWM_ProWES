import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testPlayerBasicPlayback() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 2000));
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 4000));

        Main.Player player = new Main.Player(playlist);

        // Start playing
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance 500 ms
        player.tick(500);
        assertEquals(500L, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance another 2500 ms, reaching end of first track
        player.tick(2500);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(0L, player.getCurrentIndex()); // Stay on track 0 because stopped at the end
    }

    @Test
    void testPlayerSeeking() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 2000));
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 4000));

        Main.Player player = new Main.Player(playlist);

        player.play();

        // Seek to 1500 ms within the first track
        player.seek(1500L);
        assertEquals(1500L, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Seek past track duration should go to end and stop playback
        player.seek(5000L);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getCurrentIndex()); // Still on track 0 because stopped at the end
        assertEquals(2000L, player.getPositionMs()); // Clamped to track duration

        // Seek to negative time
        player.seek(-10L);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getCurrentIndex()); // Still on track 0 because stopped at the end
        assertEquals(0L, player.getPositionMs()); // Clamped to 0
    }

    @Test
    void testPlayerNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 2000));
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 4000));

        Main.Player player = new Main.Player(playlist);

        player.play();

        // Move to next track
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getCurrentIndex()); // Next track, state reset to STOPPED
        assertEquals(0L, player.getPositionMs()); // Position reset on track change

        // Move back to first track
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getCurrentIndex()); // Back to track 0, state reset to STOPPED
        assertEquals(0L, player.getPositionMs()); // Position reset on track change

        // Cannot move previous beyond track list start
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getCurrentIndex()); // Still on track 0
        assertEquals(0L, player.getPositionMs()); // Position unchanged

        // Cannot move to track beyond playlist end
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1L, player.getCurrentIndex()); // Still on track 1, state reset to STOPPED due to track limit
        assertEquals(0L, player.getPositionMs()); // Position unchanged
    }

    @Test
    void testPlayerVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 2000));

        Main.Player player = new Main.Player(playlist);

        // Check initial state
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Mute player, effective volume becomes zero
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Increase volume above max, clamped to 100
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Decrease volume below min, clamped to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute player, effective volume matches volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
    }
}