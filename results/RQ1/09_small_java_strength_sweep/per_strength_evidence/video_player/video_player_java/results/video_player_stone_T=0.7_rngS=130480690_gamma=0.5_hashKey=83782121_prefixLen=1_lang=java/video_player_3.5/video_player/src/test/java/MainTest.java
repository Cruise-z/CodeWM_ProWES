import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Player player;
    private Main.Playlist playlist;
    private Main.MediaTrack track1;
    private Main.MediaTrack track2;

    @BeforeEach
    public void setUp() {
        track1 = new Main.MediaTrack("track1", "Song One", 1000);
        track2 = new Main.MediaTrack("track2", "Song Two", 1500);
        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStopStateMachine() {
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testTickDrivenProgression() {
        player.play();
        assertEquals(0, player.getPositionMs());
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        player.tick(600); // Should go to 1100, then stop at 1000
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex()); // Automatically moved to next track
    }

    @Test
    public void testSeekWithBounds() {
        player.seek(500); // Seeking before playing
        assertEquals(500, player.getPositionMs());
        player.seek(1200); // Seeking beyond current track's duration
        assertEquals(1000, player.getPositionMs());
        assertEquals(track1, player.getCurrentTrack());
        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(1200, player.seek(1200)); // Seeking beyond next track's duration
        assertEquals(1500, player.getPositionMs());
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testNextPreviousNavigationBounds() {
        assertTrue(player.next()); // Should succeed
        assertFalse(player.next()); // Should fail, reached end of playlist
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous()); // Should succeed
        assertFalse(player.previous()); // Should fail, reached beginning of playlist
        assertEquals(0, player.getCurrentIndex());

        assertEquals(0, player.getPositionMs());
        player.next();
        assertEquals(1000, player.getPositionMs()); // Should be end of track1
    }

    @Test
    public void testVolumeMuteControl() {
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(120); // Volume too high, should clamp to 100
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(25);
        assertEquals(25, player.getVolume());
        assertEquals(25, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(25, player.getEffectiveVolume());
    }
}