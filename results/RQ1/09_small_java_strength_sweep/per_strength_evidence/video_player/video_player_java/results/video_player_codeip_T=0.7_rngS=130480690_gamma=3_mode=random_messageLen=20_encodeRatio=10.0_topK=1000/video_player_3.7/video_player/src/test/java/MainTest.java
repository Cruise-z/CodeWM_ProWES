import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testPlayerStateMachine() {
        // Create playlist
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 5000));

        // Create player with playlist
        Main.Player player = new Main.Player(playlist);

        // Initial state check
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());

        // Play the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Simulate time passage
        player.tick(1000); // 1 second passes
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(1000, player.getPositionMs());

        // Pause the player
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(1000, player.getPositionMs());

        // Unpause the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(1000, player.getPositionMs());

        // Simulate time passage
        player.tick(1500); // Another 1.5 seconds passes
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(2500, player.getPositionMs());

        // Auto-STOPPED at end-of-track
        player.tick(10000); // Pass time until track ends
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(3000, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigation() {
        // Create playlist
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 5000));

        // Create player with playlist
        Main.Player player = new Main.Player(playlist);

        // Seek within current track
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.seek(1000));
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs());

        // Seeking beyond bounds clamps position at duration
        assertEquals(playlist.get(0).getDurationMs(), player.seek(10000));
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(playlist.get(0).getDurationMs(), player.getPositionMs());

        // Navigation to the next track
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Navigation to the previous track
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Attempting to go previous again stays at the same track
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Navigating past last track remains on the last track
        assertTrue(player.next());
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testVolumeControl() {
        // Create playlist
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 5000));

        // Create player with playlist
        Main.Player player = new Main.Player(playlist);

        // Initial volume check
        assertEquals(50, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Increase volume
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Decrease volume below range
        player.setVolume(-5);
        assertEquals(0, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Increase volume above range
        player.setVolume(105);
        assertEquals(100, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Mute
        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        assertEquals(100, player.getVolume()); // Original volume unchanged

        // Unmute, volume restored
        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
        assertEquals(100, player.getVolume()); // Original volume restored
    }

    @Test
    void testWiringReturnsCleanly() {
        // Call main method
        Main.main(new String[]{});
        // Since the main method is deterministic and does not throw exceptions,
        // we implicitly test that it returns cleanly by not asserting an exception.
        // Additional assertions can be performed if there were side-effect outputs,
        // but in this case, nothing is asserted as per protocol.
    }
}