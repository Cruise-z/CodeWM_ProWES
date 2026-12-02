import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        // Initialize a sample playlist with two tracks
        playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("track1", "Song One", 5000);
        MediaTrack track2 = new MediaTrack("track2", "Song Two", 7000);
        playlist.add(track1);
        playlist.add(track2);

        // Initialize player with the sample playlist
        player = new Player(playlist);
    }

    @Test
    public void testPlayPauseStopStateMachine() {
        assertEquals(State.STOPPED, player.getState());

        player.play();
        assertEquals(State.PLAYING, player.getState());

        player.pause();
        assertEquals(State.PAUSED, player.getState());

        player.stop();
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(-1, player.getCurrentIndex());
    }

    @Test
    public void testTickDrivenProgression() {
        player.play();
        assertEquals(State.PLAYING, player.getState());
        assertEquals(0, player.getPositionMs());

        player.tick(2500);
        assertEquals(2500, player.getPositionMs());

        player.tick(3000);
        assertEquals(5500, player.getPositionMs());

        player.tick(2000); // Should auto-stop at end of track
        assertEquals(5000, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClampBounds() {
        player.play();
        assertEquals(0, player.getPositionMs());

        player.seek(-1000); // Clamps to 0
        assertEquals(0, player.getPositionMs());

        player.seek(6000); // Clamps to duration of track1 (5000)
        assertEquals(5000, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    public void testNextPreviousNavigationBounds() {
        assertEquals(-1, player.getCurrentIndex());

        assertTrue(player.next()); // Moves to track 1
        assertEquals(0, player.getCurrentIndex());

        assertFalse(player.next()); // No next track available
        assertEquals(0, player.getCurrentIndex());

        assertTrue(player.previous()); // Moves back to initial state
        assertEquals(-1, player.getCurrentIndex());

        assertFalse(player.previous()); // No previous track available
        assertEquals(-1, player.getCurrentIndex());

        player.play();
        assertTrue(player.next()); // Moves to track 2
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous()); // Moves back to track 1
        assertEquals(0, player.getCurrentIndex());

        player.stop();
        assertTrue(player.next()); // Moves to track 2
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous()); // Moves back to track 1
        assertEquals(0, player.getCurrentIndex());

        player.stop();
        assertFalse(player.previous()); // No previous track available when stopped
        assertEquals(-1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(120); // Clamps to 100
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10); // Clamps to 0
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(75, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());
    }
}