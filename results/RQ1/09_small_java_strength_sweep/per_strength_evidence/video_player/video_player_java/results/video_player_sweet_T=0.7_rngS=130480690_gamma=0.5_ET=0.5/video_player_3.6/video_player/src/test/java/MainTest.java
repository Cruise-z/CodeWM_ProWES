import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainDemo() {
        // This test ensures that the Main.main() method runs without errors
        // and sets up the player correctly.
        Main.main(new String[]{});
    }

    @Test
    void testPlaybackStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 3000));
        
        Main.Player player = new Main.Player(playlist);

        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play starts playback
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick advances position
        player.tick(500);
        assertEquals(500L, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Clamps position at duration
        player.tick(2000);
        assertEquals(2000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Stopped after end-of-track
        player.play();
        player.tick(4000);
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testSeekAndNavigationBounds() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 3000));
        
        Main.Player player = new Main.Player(playlist);

        // Seek within bounds
        player.seek(1500L);
        assertEquals(1500L, player.getPositionMs());

        // Seek less than 0 clamps to 0
        player.seek(-100L);
        assertEquals(0L, player.getPositionMs());

        // Seek greater than duration clamps to duration
        player.seek(2500L);
        assertEquals(2000L, player.getPositionMs());

        // Next moves to next track and resets position
        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(2, player.getCurrentIndex());
        assertEquals(Main.State.PAUSED, player.getState());

        // Previous moves to previous track and resets position
        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.PAUSED, player.getState());

        // Cannot go previous if already at first track
        assertFalse(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.PAUSED, player.getState());

        // Cannot go next if already at last track
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.PAUSED, player.getState());
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        
        Main.Player player = new Main.Player(playlist);

        // Default volume is 50
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        // Mute sets effective volume to 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute restores original volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Volume clamps to [0, 100]
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
    }
}