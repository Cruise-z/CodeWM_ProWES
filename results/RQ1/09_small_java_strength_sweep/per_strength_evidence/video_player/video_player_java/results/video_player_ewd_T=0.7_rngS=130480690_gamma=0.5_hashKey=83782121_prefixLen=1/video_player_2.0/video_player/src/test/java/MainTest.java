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

        // Initialize a player with the sample playlist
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
    }

    @Test
    public void testTickDrivenProgression() {
        player.play();
        assertEquals(0, player.getPositionMs());

        player.tick(1000);
        assertEquals(1000, player.getPositionMs());

        player.tick(3000);
        assertEquals(4000, player.getPositionMs());

        player.tick(2000);
        assertEquals(5000, player.getPositionMs()); // Should be clamped at duration
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClampingToBounds() {
        player.play();

        assertEquals(0, player.seek(-1)); // Clamps to 0

        assertEquals(2500, player.seek(2500));

        assertEquals(5000, player.seek(10000)); // Clamps to duration
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    public void testNextPreviousNavigationBounds() {
        assertEquals(-1, player.getCurrentIndex());

        assertTrue(player.next());
        assertEquals(0, player.getCurrentIndex());

        assertFalse(player.next());
        assertEquals(0, player.getCurrentIndex());

        assertTrue(player.previous());
        assertEquals(-1, player.getCurrentIndex());

        assertFalse(player.previous());
        assertEquals(-1, player.getCurrentIndex());

        player.play();
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());

        assertEquals(0, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeAndMuteControl() {
        assertEquals(50, player.getVolume());

        player.setVolume(120);
        assertEquals(100, player.getVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());

        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }
}