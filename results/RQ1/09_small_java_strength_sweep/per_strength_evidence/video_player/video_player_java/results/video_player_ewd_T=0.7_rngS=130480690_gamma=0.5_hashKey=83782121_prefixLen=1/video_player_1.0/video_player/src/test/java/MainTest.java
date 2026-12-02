import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        // Initialize a sample playlist
        playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("track1", "Song One", 30000); // 30 seconds
        MediaTrack track2 = new MediaTrack("track2", "Song Two", 45000); // 45 seconds
        playlist.add(track1);
        playlist.add(track2);

        // Initialize player with the playlist
        player = new Player(playlist);
    }

    @Test
    public void testPlayerStateTransitions() {
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testTickDrivenProgression() {
        player.play();
        player.tick(5000);
        assertEquals(5000, player.getPositionMs());
        assertEquals(30000, player.getDurationMs());

        player.tick(25000);
        assertEquals(30000, player.getPositionMs()); // Clamped at duration
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClamping() {
        player.seek(-10000);
        assertEquals(0, player.getPositionMs());

        player.seek(50000);
        assertEquals(30000, player.getPositionMs()); // Clamped at duration of first track

        player.next();
        player.seek(50000);
        assertEquals(45000, player.getPositionMs()); // Clamped at duration of second track
    }

    @Test
    public void testNavigationBounds() {
        assertFalse(player.previous()); // No previous track

        player.next();
        assertTrue(player.next()); // Navigate to second track
        assertFalse(player.next()); // No next track

        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(30000, player.getDurationMs());

        player.previous();
        assertEquals(0, player.getCurrentIndex()); // Already at first track
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());
    }
}