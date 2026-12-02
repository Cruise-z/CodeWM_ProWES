
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;
    private MediaTrack track1;
    private MediaTrack track2;

    @BeforeEach
    public void setUp() {
        // Initialize track objects
        track1 = new MediaTrack("t1", "Demo Track 1", 1000);
        track2 = new MediaTrack("t2", "Demo Track 2", 2000);

        // Create a sample playlist and add tracks
        playlist = new Playlist();
        playlist.add(track1);
        playlist.add(track2);

        // Create a player with the playlist
        player = new Player(playlist);
    }

    @Test
    public void testPlayerStateMachine() {
        // Initial state is STOPPED
        assertEquals(State.STOPPED, player.getState());

        // Play the player
        player.play();
        assertEquals(State.PLAYING, player.getState());

        // Advance time by 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());
        assertEquals(State.PLAYING, player.getState());

        // Advance time until the end of the track
        player.tick(600);
        assertEquals(1000, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());

        // Pause should have no effect because the player is STOPPED
        player.pause();
        assertEquals(State.STOPPED, player.getState());

        // Play again should resume playing from the start of the track
        player.play();
        assertEquals(State.PLAYING, player.getState());

        // Seek to 700ms
        player.seek(700);
        assertEquals(700, player.getPositionMs());
        assertEquals(State.PLAYING, player.getState());

        // Seek outside the valid range should clamp to track duration
        player.seek(2000);
        assertEquals(1000, player.getPositionMs());
        assertEquals(State.PLAYING, player.getState());

        // Seek outside the valid range should clamp to 0
        player.seek(-1);
        assertEquals(0, player.getPositionMs());
        assertEquals(State.PLAYING, player.getState());

        // Stop should go back to STOPPED state
        player.stop();
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testNavigation() {
        // Navigate to the next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(2000, player.getDurationMs());
        assertEquals(State.STOPPED, player.getState());

        // Navigate back to the previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(1000, player.getDurationMs());
        assertEquals(State.STOPPED, player.getState());

        // Navigate to the next track, then try next again (should fail)
        assertTrue(player.next());
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());

        // Navigate back twice (should fail on second attempt)
        assertTrue(player.previous());
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        // Default volume is 50
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Increase volume above max should clamp to 100
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Decrease volume below min should clamp to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Restore to 50 and mute the player
        player.setVolume(50);
        player.mute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player, effective volume should match set volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntryPoint() {
        // This test checks that Main.main runs without exceptions
        Main.main(new String[]{});
    }
}