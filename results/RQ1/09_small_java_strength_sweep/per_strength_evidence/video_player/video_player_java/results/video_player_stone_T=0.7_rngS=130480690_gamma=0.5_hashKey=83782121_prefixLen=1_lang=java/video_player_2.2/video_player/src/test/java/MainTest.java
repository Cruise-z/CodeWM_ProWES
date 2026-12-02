import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("track1", "Track One", 5000);
        MediaTrack track2 = new MediaTrack("track2", "Track Two", 7000);
        playlist.add(track1);
        playlist.add(track2);
        player = new Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testTickProgression() {
        player.play();
        player.tick(1000);
        assertEquals(1000L, player.getPositionMs());
        player.tick(5000); // Should go beyond the track duration
        assertEquals(5000L, player.getDurationMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(5000L, player.getPositionMs()); // Should be clamped to duration
    }

    @Test
    public void testSeekClamping() {
        player.seek(-1000); // Below zero
        assertEquals(0L, player.getPositionMs());
        player.seek(10000); // Above duration
        assertEquals(5000L, player.getDurationMs());
        assertEquals(5000L, player.getPositionMs()); // Should be clamped to duration
    }

    @Test
    public void testNavigationBounds() {
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertFalse(player.next()); // No next track
        assertEquals(1, player.getCurrentIndex());
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.previous()); // No previous track
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(100, player.getVolume());
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        player.setVolume(110); // Above max
        assertEquals(100, player.getVolume());
        player.setVolume(-10); // Below min
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}