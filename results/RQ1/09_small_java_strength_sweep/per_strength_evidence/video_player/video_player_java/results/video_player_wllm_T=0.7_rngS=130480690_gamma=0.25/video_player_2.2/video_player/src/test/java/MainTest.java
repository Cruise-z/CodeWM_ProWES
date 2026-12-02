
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
        // Initialize MediaTracks
        track1 = new MediaTrack("t1", "Demo Track 1", 1000);
        track2 = new MediaTrack("t2", "Demo Track 2", 2000);

        // Initialize Playlist and add MediaTracks
        playlist = new Playlist();
        playlist.add(track1);
        playlist.add(track2);

        // Initialize Player with the Playlist
        player = new Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        // Initial state is STOPPED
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
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testTickDrivenProgression() {
        // Play the player
        player.play();

        // Advance 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Advance another 600ms, which should reach the end of the track
        player.tick(600);
        assertEquals(1000, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());

        // Position should remain at the end of the track after stopping
        player.tick(100);
        assertEquals(1000, player.getPositionMs());
    }

    @Test
    public void testSeekClampingAndNavigation() {
        // Seek within bounds
        player.play();
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek beyond upper bound
        player.seek(2000);
        assertEquals(1000, player.getPositionMs());

        // Seek below lower bound
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        // Navigate to next track
        assertTrue(player.next());
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());

        // Navigate back to previous track
        assertTrue(player.previous());
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());

        // Navigate past last track
        assertFalse(player.next());

        // Navigate past first track
        assertFalse(player.previous());
    }

    @Test
    public void testVolumeControl() {
        // Set volume within bounds
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Set volume above upper bound
        player.setVolume(150);
        assertEquals(100, player.getVolume());

        // Set volume below lower bound
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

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
    public void testMainMethod() {
        // Call the main method without any assertions, just to ensure it runs cleanly
        Main.main(new String[]{});
    }

    // Nested static classes to match the design
    static class MediaTrack extends Main.MediaTrack {
        public MediaTrack(String id, String title, long durationMs) {
            super(id, title, durationMs);
        }
    }

    static class Playlist extends Main.Playlist {
        public Playlist() {
            super();
        }
    }

    static class Player extends Main.Player {
        public Player(Playlist pl) {
            super(pl);
        }
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}