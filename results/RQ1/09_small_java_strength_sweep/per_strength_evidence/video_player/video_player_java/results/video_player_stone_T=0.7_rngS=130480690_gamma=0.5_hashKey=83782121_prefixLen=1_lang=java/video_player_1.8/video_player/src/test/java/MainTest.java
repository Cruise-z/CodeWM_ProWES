import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.MediaTrack track1;
    private Main.MediaTrack track2;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        track2 = new Main.MediaTrack("t2", "Demo Track 2", 1500);
        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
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
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testTickProgression() {
        player.play();
        assertEquals(0, player.getPositionMs());
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        player.tick(600); // Should reach the end of the track
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClamping() {
        player.play();
        assertEquals(1000, player.getDurationMs());
        assertEquals(0, player.getPositionMs());

        assertEquals(500, player.seek(500));
        assertEquals(500, player.getPositionMs());

        assertEquals(1000, player.seek(2000)); // Clamp to duration
        assertEquals(1000, player.getPositionMs());

        assertEquals(0, player.seek(-1)); // Clamp to 0
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testNextPreviousNavigation() {
        assertEquals(0, player.getCurrentIndex());
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertFalse(player.next()); // No next track

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.previous()); // No previous track

        assertEquals(1000, player.getDurationMs());
        assertEquals(0, player.getPositionMs());

        assertTrue(player.next());
        assertEquals(1500, player.getDurationMs());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testVolumeAndMute() {
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(120); // Clamp to 100
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10); // Clamp to 0
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.mute();
        assertEquals(50, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }
}