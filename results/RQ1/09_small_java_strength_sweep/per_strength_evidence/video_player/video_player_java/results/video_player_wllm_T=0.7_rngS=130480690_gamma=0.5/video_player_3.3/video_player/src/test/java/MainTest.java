import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testPlayerBasicOperations() {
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

        // Advance another 2500 ms, reaching end of first track
        player.tick(2500);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(2000L, player.getDurationMs());
        assertEquals(0L, player.getCurrentIndex());
    }

    @Test
    void testPlayerSeekingAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 2000));
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 3000));

        Main.Player player = new Main.Player(playlist);

        // Seek within the current track
        player.play();
        player.seek(500);
        assertEquals(500L, player.getPositionMs());
        player.stop();

        // Seek past the end of the current track
        player.play();
        player.seek(2500);
        assertEquals(2000L, player.getPositionMs()); // Clamped to track duration
        player.stop();

        // Move to the next track
        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(3000L, player.getDurationMs());
        assertEquals(1, player.getCurrentIndex());

        // Move back to the previous track
        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(2000L, player.getDurationMs());
        assertEquals(0L, player.getCurrentIndex());

        // Cannot move previous if already at the first track
        assertFalse(player.previous());
        assertEquals(0L, player.getCurrentIndex());

        // Cannot move next if already at the last track
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    void testPlayerVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 2000));

        Main.Player player = new Main.Player(playlist);

        // Check default volume and mute status
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());

        // Mute player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute player and check effective volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Set valid volume levels and check effective volume
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(0);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(100);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Clamp invalid volume levels
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
    }
}