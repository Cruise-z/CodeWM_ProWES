import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

class MainTest {
    private Main.Player player;
    private Main.Playlist playlist;
    private Main.MediaTrack track1;
    private Main.MediaTrack track2;

    @BeforeEach
    void setUp() {
        track1 = new Main.MediaTrack("1", "Track 1", 10000); // 10s track
        track2 = new Main.MediaTrack("2", "Track 2", 5000);  // 5s track

        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);

        player = new Main.Player(playlist);
    }

    @Test
    void testPlayPauseStop() {
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(10000, player.getPositionMs()); // Should be end of track 1
    }

    @Test
    void testSeekClamp() {
        player.play();
        assertEquals(0, player.getPositionMs());

        player.seek(-1);
        assertEquals(0, player.getPositionMs());

        player.seek(11000); // Beyond track 1 length
        assertEquals(10000, player.getPositionMs());

        player.seek(5000); // Within track 1 length
        assertEquals(5000, player.getPositionMs());
    }

    @Test
    void testNextPreviousNavigation() {
        player.play();
        assertEquals(0, player.getCurrentIndex());

        assertFalse(player.previous()); // No previous track

        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());

        assertFalse(player.next()); // No next track

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());

        assertFalse(player.previous()); // No previous track

        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());

        player.stop();
        assertEquals(-1, player.getCurrentIndex());

        assertFalse(player.next()); // No next track when stopped

        assertFalse(player.previous()); // No previous track when stopped
    }

    @Test
    void testVolumeMuteUnmute() {
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(120); // Above max volume
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(30); // Normal volume setting
        assertEquals(30, player.getVolume());
        assertEquals(30, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(30, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(30, player.getVolume());
        assertEquals(30, player.getEffectiveVolume());

        player.setVolume(0); // Volume zero
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }

    @Test
    void testTickProgression() {
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.play();
        assertEquals(1, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        assertEquals(10000, player.getDurationMs());
        assertEquals(1, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.tick(3000); // Advance 3 seconds
        assertEquals(3000, player.getPositionMs());

        player.pause(); // Pause playback
        assertEquals(3000, player.getPositionMs());

        player.tick(3000); // No progression when paused
        assertEquals(3000, player.getPositionMs());

        player.play();
        assertEquals(3000, player.getPositionMs());

        player.tick(9000); // Advance to end of track 1
        assertEquals(10000, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());

        assertEquals(5000, player.getDurationMs());
        assertEquals(1, player.getCurrentIndex());

        assertEquals(1, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.seek(3000); // Within track 1 length
        assertEquals(3000, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());

        assertEquals(1, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.next(); // Next track

        assertEquals(2, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        assertEquals(5000, player.getDurationMs());
        assertEquals(1, player.getCurrentIndex());

        assertEquals(2, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        assertEquals(0, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());

        assertEquals(2, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.stop();
        assertEquals(5000, player.getPositionMs()); // Should be end of track 2
        assertEquals(1, player.getCurrentIndex());

        assertEquals(2, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
    }
}