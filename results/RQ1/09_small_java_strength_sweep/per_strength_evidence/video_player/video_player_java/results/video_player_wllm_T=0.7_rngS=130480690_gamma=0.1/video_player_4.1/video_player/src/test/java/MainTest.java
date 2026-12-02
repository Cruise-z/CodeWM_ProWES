
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        // Initialize a sample playlist with media tracks
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo 1", 1500));
        playlist.add(new Main.MediaTrack("t2", "Demo 2", 2000));

        // Initialize a player with the sample playlist
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStopStates() {
        // Initial state check
        assertEquals(Main.State.STOPPED, player.getState());

        // Play and check state
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause and check state
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Stop and check state
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testTickDrivenProgressionAndEndOfTrackStop() {
        // Play from beginning
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getPositionMs());

        // Tick forward
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Tick forward beyond track duration (should end on time)
        player.tick(1500);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1500, player.getPositionMs());

        // Verify we did not move to the next track
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testSeekBoundsClampingAndNavigation() {
        // Seek within bounds and verify clamping
        player.seek(1500);
        assertEquals(1500, player.getPositionMs());

        // Seek outside lower bound (should clamp to start)
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        // Seek outside upper bound (should clamp to end)
        player.seek(5000);
        assertEquals(1500, player.getPositionMs());

        // Move to next track and verify clamping
        assertTrue(player.next());
        player.seek(2000);
        assertEquals(2000, player.getPositionMs());

        // Verify effective end position at new track
        player.tick(2000);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(2000, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());

        // Verify navigating to previous track resets position and stops
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());

        // Verify navigating to previous track out of bounds does nothing
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());

        // Verify navigating to next track out of bounds does nothing
        player.seek(2000);
        player.tick(2000);
        player.stop();
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControlMuteUnmute() {
        // Verify initial volume and mute states
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Increase volume above bounds and verify clamping
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Decrease volume below bounds and verify clamping
        player.setVolume(-15);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Mute player and verify effective volume becomes zero while actual volume persists
        player.setVolume(60);
        player.mute();
        assertEquals(60, player.getVolume());
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute player and verify effective volume resets to actual volume value
        player.unmute();
        assertEquals(60, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(60, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntryPointDeterministicAndHeadless() {
        // Verify deterministic entry point in Main
        // Note that assertions for Main.main output need different mocking approaches due to stdout redirection
        // Here we instead assume it should run without exceptions and cleanup correctly
        Main.main(null); // Execute entry point with null args
    }
}