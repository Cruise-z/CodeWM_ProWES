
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
        // Initialize tracks
        track1 = new MediaTrack("t1", "Demo Track 1", 1000);
        track2 = new MediaTrack("t2", "Demo Track 2", 2000);

        // Initialize playlist and add tracks
        playlist = new Playlist();
        playlist.add(track1);
        playlist.add(track2);

        // Initialize player with the playlist
        player = new Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        // Initial state check
        assertEquals(State.STOPPED, player.getState());

        // Play the player
        player.play();
        assertEquals(State.PLAYING, player.getState());

        // Pause the player
        player.pause();
        assertEquals(State.PAUSED, player.getState());

        // Stop the player
        player.stop();
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    public void testTickDrivenProgression() {
        // Play the player
        player.play();

        // Tick the player by 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(State.PLAYING, player.getState());

        // Tick the player by 600ms more, reaching the end of the track
        player.tick(600);
        assertEquals(1000, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    public void testSeekBounds() {
        // Play the player
        player.play();

        // Seek within bounds
        long seekPosition = player.seek(500);
        assertEquals(500, seekPosition);

        // Seek beyond upper bound
        seekPosition = player.seek(2000);
        assertEquals(1000, seekPosition);

        // Seek below lower bound
        seekPosition = player.seek(-100);
        assertEquals(0, seekPosition);
    }

    @Test
    public void testNavigationBounds() {
        // Navigate to next track
        assertTrue(player.next());
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());

        // Navigate to next track again (should stay on last track)
        assertFalse(player.next());

        // Navigate back to previous track
        assertTrue(player.previous());
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());

        // Navigate back to previous track again (should stay on first track)
        assertFalse(player.previous());
    }

    @Test
    public void testVolumeControl() {
        // Set volume within bounds
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume above upper bound
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Set volume below lower bound
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntryPoint() {
        // Call the main entry point
        Main.main(new String[0]);
        // This test checks that the main method runs without exceptions and returns cleanly
    }

    // Nested classes to access static inner classes in Main
    private static class MediaTrack extends Main.MediaTrack {
        public MediaTrack(String id, String title, long durationMs) {
            super(id, title, durationMs);
        }
    }

    private static class Playlist extends Main.Playlist {
        public Playlist() {
            super();
        }
    }

    private static class Player extends Main.Player {
        public Player(Playlist pl) {
            super(pl);
        }
    }

    private static enum State {
        STOPPED,
        PLAYING,
        PAUSED;
    }
}