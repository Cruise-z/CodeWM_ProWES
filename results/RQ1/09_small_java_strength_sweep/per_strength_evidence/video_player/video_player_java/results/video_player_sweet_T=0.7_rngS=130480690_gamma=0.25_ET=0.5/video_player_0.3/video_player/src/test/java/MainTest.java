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
        track1 = new Main.MediaTrack("t1", "Demo Track 1", 2000);
        track2 = new Main.MediaTrack("t2", "Demo Track 2", 3000);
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
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        player.tick(1500);
        assertEquals(2000, player.getPositionMs()); // Reached end of track1

        player.tick(1000); // Should stop at track2
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigation() {
        player.seek(1500);
        assertEquals(1500, player.getPositionMs());

        player.seek(4000); // Clamps to track1 duration
        assertEquals(2000, player.getPositionMs());

        player.seek(0);
        assertEquals(0, player.getPositionMs());

        assertTrue(player.next());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        assertFalse(player.next()); // Already at last track
        assertEquals(Main.State.STOPPED, player.getState());

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        assertFalse(player.previous()); // Already at first track
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.setVolume(120); // Clamps to max volume
        assertEquals(100, player.getVolume());

        player.setVolume(-10); // Clamps to min volume
        assertEquals(0, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume()); // Volume is still 0

        player.setVolume(50);
        assertEquals(50, player.getEffectiveVolume());

        player.mute();
        assertEquals(0, player.getEffectiveVolume());
    }
}