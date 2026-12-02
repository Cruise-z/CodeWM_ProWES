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
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testTickProgression() {
        player.play();
        player.tick(1000);
        assertEquals(1000L, player.getPositionMs());
        player.tick(2500);
        assertEquals(3000L, player.getPositionMs()); // Reached end of track 1
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClamping() {
        player.play();
        player.seek(-1000L); // Seek below 0
        assertEquals(0L, player.getPositionMs());
        player.tick(3000L); // Move to end of track 1
        player.seek(5000L); // Seek beyond duration
        assertEquals(3000L, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        player.play();
        assertTrue(player.next()); // Move to track 2
        assertFalse(player.next()); // Already at last track
        assertTrue(player.previous()); // Move to track 1
        assertFalse(player.previous()); // Already at first track
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        player.setVolume(120); // Volume above max
        assertEquals(100, player.getVolume());
        player.setVolume(-10); // Volume below min
        assertEquals(0, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntryPoint() {
        Main.main(new String[0]); // Ensure no exceptions and returns cleanly
    }
}