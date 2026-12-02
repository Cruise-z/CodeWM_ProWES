
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testPlayerStateMachine() {
        // Create and configure a playlist
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track", 1000));
        playlist.add(new Main.MediaTrack("t2", "Second Track", 2000));

        // Initialize player with playlist
        Main.Player player = new Main.Player(playlist);

        // Initial state checks
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Play and advance time
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Pause the player
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(500, player.getPositionMs());

        // Play and advance time further
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(1000);
        assertEquals(Main.State.STOPPED, player.getState()); // Should automatically stop at the end of the track
        assertEquals(1000, player.getPositionMs());

        // Play the next track
        assertTrue(player.next());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Attempt to play the next track again (should remain at last track)
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Go to the previous track
        assertTrue(player.previous());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Attempt to go to the previous track again (should remain at the first track)
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Play and seek forward
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        player.seek(1000000000); // Out of bounds seek
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs());

        // Play and seek backward
        player.seek(0);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());

        // Play and advance time
        player.seek(1000);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs());

        // Play and advance time
        player.seek(500);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(500, player.getPositionMs());
    }

    @Test
    void testVolumeControl() {
        // Create and configure a playlist
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track", 1000));

        // Initialize player with playlist
        Main.Player player = new Main.Player(playlist);

        // Initial volume check
        assertEquals(50, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Mute and unmute
        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Change volume
        player.setVolume(120); // Out of bounds high volume
        assertEquals(100, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
        player.setVolume(-5); // Out of bounds low volume
        assertEquals(0, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.setVolume(75); // Normal range
        assertEquals(75, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    void testPlayerSeekAndBoundaries() {
        // Create and configure a playlist
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track", 1000));
        playlist.add(new Main.MediaTrack("t2", "Second Track", 2000));

        // Initialize player with playlist
        Main.Player player = new Main.Player(playlist);

        // Initial checks
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Seek within boundaries of the first track
        player.seek(500);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(500, player.getPositionMs());

        // Seek to the end boundary of the first track
        player.seek(1000);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(1000, player.getPositionMs());

        // Seek past end boundary of the first track, auto-stop and stay within duration bounds
        player.seek(1000000000);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(1000, player.getPositionMs());

        // Switch to the next track and seek
        assertTrue(player.next());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        player.seek(1000000000);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(2000, player.getPositionMs());

        // Attempt out-of-bound negative seeks
        player.seek(-5);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testPlaylistNavigation() {
        // Create and configure a playlist
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track", 1000));
        playlist.add(new Main.MediaTrack("t2", "Second Track", 2000));
        playlist.add(new Main.MediaTrack("t3", "Third Track", 3000));

        // Initialize player with playlist
        Main.Player player = new Main.Player(playlist);

        // Initial checks
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Navigate next
        assertTrue(player.next());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Advance to the next
        assertTrue(player.next());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(2, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Attempt to advance beyond the last track
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(2, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Attempt to go to the previous
        assertTrue(player.previous());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Attempt to go to the previous
        assertTrue(player.previous());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Attempt to go to the previous beyond the first track
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }
}