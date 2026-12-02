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
        track1 = new Main.MediaTrack("1", "Track 1", 5000);
        track2 = new Main.MediaTrack("2", "Track 2", 7000);

        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);

        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStopStateTransitions() {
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
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(3000);
        assertEquals(3000, player.getPositionMs());

        player.tick(2500); // Should go to 5500ms and then stop
        assertEquals(5000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigationBounds() {
        assertEquals(5000, player.getDurationMs()); // First track's duration

        player.seek(2500);
        assertEquals(2500, player.getPositionMs());

        player.seek(-1);
        assertEquals(0, player.getPositionMs());

        player.seek(6000); // Clamps at max duration
        assertEquals(5000, player.getPositionMs());

        assertTrue(player.next());
        assertEquals(7000, player.getDurationMs()); // Second track's duration
        assertEquals(0, player.getPositionMs());

        assertTrue(player.previous());
        assertEquals(5000, player.getDurationMs()); // Back to first track
        assertEquals(0, player.getPositionMs());

        assertFalse(player.previous()); // Can't go below 0
        assertEquals(5000, player.getDurationMs());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControlMuteUnmute() {
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(120); // Clamps at 100
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(30); // Sets to 30
        assertEquals(30, player.getVolume());
        assertEquals(30, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(30, player.getEffectiveVolume());
    }
}