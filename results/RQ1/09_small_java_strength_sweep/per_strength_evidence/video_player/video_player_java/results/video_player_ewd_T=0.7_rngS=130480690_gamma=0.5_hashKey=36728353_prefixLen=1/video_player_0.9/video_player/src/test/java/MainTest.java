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
        track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);
        track2 = new Main.MediaTrack("t2", "Demo Track 2", 4000);
        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testTickDrivenProgression() {
        player.play();
        player.tick(1000);
        assertEquals(1000, player.getPositionMs());

        player.tick(2000);
        assertEquals(3000, player.getPositionMs());

        player.tick(1000);
        assertEquals(3000, player.getPositionMs()); // Ensure it stops at the end of the track
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClamping() {
        player.play();
        player.tick(1000);

        player.seek(500);
        assertEquals(500, player.getPositionMs());

        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        player.seek(4000);
        assertEquals(3000, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        player.play();
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(4000, player.getDurationMs());

        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(3000, player.getDurationMs());

        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testVolumeAndMute() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(120);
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
        assertEquals(75, player.getEffectiveVolume());
    }
}