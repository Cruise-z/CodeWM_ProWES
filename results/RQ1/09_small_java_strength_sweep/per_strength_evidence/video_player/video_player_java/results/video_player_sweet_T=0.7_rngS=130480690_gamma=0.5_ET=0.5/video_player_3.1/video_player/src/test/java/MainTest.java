import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testPlayerBasicPlayback() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 3000));

        Main.Player player = new Main.Player(playlist);

        // Start playing
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(2000, player.getDurationMs());

        // Advance another 1500ms, reaching the end of the track
        player.tick(1500);
        assertEquals(2000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Ensure we moved to the next track
        assertTrue(player.next());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(3000, player.getDurationMs());
    }

    @Test
    void testPlayerSeeking() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));

        Main.Player player = new Main.Player(playlist);

        // Seek to position 1000ms
        player.seek(1000);
        assertEquals(1000, player.getPositionMs());

        // Seek to position beyond track duration (clamp to max)
        player.seek(2500);
        assertEquals(2000, player.getPositionMs());

        // Seek to negative position (clamp to min)
        player.seek(-100);
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testPlayerNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 3000));

        Main.Player player = new Main.Player(playlist);

        // Move to the next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.PLAYING, player.getState());

        // Move back to the previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.PLAYING, player.getState());

        // Try to move to the previous track again (should stay at first track)
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.PLAYING, player.getState());

        // Move to the next track
        assertTrue(player.next());

        // Move beyond the last track (should stop and remain at the last track)
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    void testPlayerVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));

        Main.Player player = new Main.Player(playlist);

        // Check initial volume settings
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume to 0
        player.setVolume(0);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Set volume to 100
        player.setVolume(100);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Set volume above max (clamp to max)
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Set volume below min (clamp to min)
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }
}