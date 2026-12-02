import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("track1", "Song One", 1000);
        MediaTrack track2 = new MediaTrack("track2", "Song Two", 1500);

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
        assertEquals(-1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testTickProgression() {
        player.play();
        assertEquals(0, player.getPositionMs());
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        player.tick(600); // Should go beyond the track length
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs()); // Should be at the track's end
    }

    @Test
    public void testSeekClamp() {
        player.play();
        assertEquals(0, player.getPositionMs());
        player.seek(500); // Normal seek
        assertEquals(500, player.getPositionMs());
        player.seek(-100); // Below zero
        assertEquals(0, player.getPositionMs());
        player.seek(2000); // Beyond track length
        assertEquals(1000, player.getPositionMs()); // Should be at the track's end
    }

    @Test
    public void testNextPreviousNavigation() {
        assertEquals(-1, player.getCurrentIndex());
        assertTrue(player.next()); // First track
        assertEquals(0, player.getCurrentIndex());
        assertTrue(player.next()); // Second track
        assertEquals(1, player.getCurrentIndex());
        assertFalse(player.next()); // No more tracks
        assertEquals(1, player.getCurrentIndex());
        assertTrue(player.previous()); // Back to first track
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.previous()); // No more tracks before first
        assertEquals(0, player.getCurrentIndex());
        player.stop();
        assertFalse(player.next()); // No navigation possible when stopped
    }

    @Test
    public void testVolumeMuteUnmute() {
        assertEquals(50, player.getVolume()); // Default volume
        assertEquals(50, player.getEffectiveVolume());
        player.setVolume(120); // Volume too high
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
        player.setVolume(10); // Valid volume
        assertEquals(10, player.getVolume());
        assertEquals(10, player.getEffectiveVolume());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(10, player.getEffectiveVolume());
        player.setVolume(0); // Minimum volume
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        player.setVolume(100); // Maximum volume
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertEquals(100, player.getEffectiveVolume());
    }

    @Test
    public void testDeterministicDemo() {
        Main.main(new String[0]); // Should run without exceptions
        // No assertions needed since main is a simple demonstration
    }
}