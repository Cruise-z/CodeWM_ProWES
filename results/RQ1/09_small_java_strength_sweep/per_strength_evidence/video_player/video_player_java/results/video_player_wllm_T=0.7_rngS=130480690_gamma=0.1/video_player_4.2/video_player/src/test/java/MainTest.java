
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
        
        // Tick forward
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Tick forward until end
        player.tick(1500);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs()); // Should stop and reset position at the end
    }

    @Test
    public void testSeekClampingAndNavigationBounds() {
        // Seek within bounds and check position
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek outside upper bound and check position clamp
        player.seek(2000);
        assertEquals(1500, player.getPositionMs()); // Duration of first track is 1500ms

        // Seek outside lower bound and check position clamp
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        // Navigate to next track and check position and track information
        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals("Demo 2", player.getCurrentTrack().getTitle());

        // Navigate to previous track and check position and track information
        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals("Demo 1", player.getCurrentTrack().getTitle());

        // Attempt to navigate beyond first track and check failure
        assertFalse(player.previous());

        // Attempt to navigate beyond last track and check failure
        player.next();
        player.next();
        assertFalse(player.next());

        // Verify total tracks
        assertEquals(2, playlist.size());
        assertEquals(Arrays.asList("Demo 1", "Demo 2"),
                playlist.all().stream().map(Main.MediaTrack::getTitle).toList());
    }

    @Test
    public void testVolumeControlMuteUnmute() {
        // Verify initial volume
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        // Increase volume and verify clamping up to 100
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Decrease volume and verify clamping down to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Restore moderate volume and mute then verify effective volume becomes 0 while actual volume preserves
        player.setVolume(60);
        player.mute();
        assertEquals(60, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        // Unmute and verify effective volume becomes actual volume
        player.unmute();
        assertEquals(60, player.getVolume());
        assertEquals(60, player.getEffectiveVolume());
        assertFalse(player.isMuted());
    }
}