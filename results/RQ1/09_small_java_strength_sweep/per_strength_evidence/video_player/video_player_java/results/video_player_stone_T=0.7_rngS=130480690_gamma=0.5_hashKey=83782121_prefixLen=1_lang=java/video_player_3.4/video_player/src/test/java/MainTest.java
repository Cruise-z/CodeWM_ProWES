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
        player.play();
        assertEquals(0, player.getPositionMs());
        player.seek(500); // Normal seek
        assertEquals(500, player.getPositionMs());
        player.seek(-100); // Clamps to 0
        assertEquals(0, player.getPositionMs());
        player.seek(1200); // Clamps to duration of track1 (1000)
        assertEquals(1000, player.getPositionMs());
        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(1500, player.getDurationMs());
        player.seek(2000); // Clamps to duration of track2 (1500)
        assertEquals(1500, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeAndMuteControl() {
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(30);
        assertEquals(30, player.getVolume());
        assertEquals(30, player.getEffectiveVolume());

        player.setVolume(-10); // Clamps to 0
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(110); // Clamps to 100
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }

    @Test
    public void testNextPreviousNavigationBounds() {
        assertEquals(0, player.getCurrentIndex());

        assertFalse(player.previous()); // Should fail, at start
        assertEquals(0, player.getCurrentIndex());

        assertTrue(player.next()); // Should succeed
        assertEquals(1, player.getCurrentIndex());

        assertFalse(player.next()); // Should fail, at end
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous()); // Should succeed
        assertEquals(0, player.getCurrentIndex());

        assertFalse(player.previous()); // Should fail, at start again
        assertEquals(0, player.getCurrentIndex());

        assertEquals(1000, player.getDurationMs());
        assertEquals(1, playlist.size());

        assertTrue(player.next()); // Should succeed
        assertEquals(1, player.getCurrentIndex());

        assertEquals(1500, player.getDurationMs());
        assertEquals(1, playlist.size());

        assertFalse(player.next()); // Should fail, at end again
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous()); // Should succeed
        assertEquals(0, player.getCurrentIndex());

        assertEquals(1000, player.getDurationMs());
        assertEquals(1, playlist.size());

        assertFalse(player.previous()); // Should fail, at start again
        assertEquals(0, player.getCurrentIndex());

        assertEquals(1000, player.getDurationMs());
        assertEquals(1, playlist.size());
    }
}