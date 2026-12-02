import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(1000);
        assertEquals(1000, player.getPositionMs());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.tick(1000);
        assertEquals(1000, player.getPositionMs()); // Position should not change while paused

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(2000);
        assertEquals(3000, player.getPositionMs()); // Reached end of first track

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs()); // Position resets on stop
    }

    @Test
    public void testSeek() {
        player.play();
        player.tick(1000);

        player.seek(2000);
        assertEquals(2000, player.getPositionMs());

        player.seek(-100);
        assertEquals(0, player.getPositionMs()); // Clamp to start

        player.seek(5000);
        assertEquals(3000, player.getPositionMs()); // Clamp to end of track
    }

    @Test
    public void testNavigation() {
        player.play();
        player.tick(3000); // End of first track

        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs()); // Position resets on next
        assertEquals(Main.State.STOPPED, player.getState()); // State resets on next

        assertFalse(player.next()); // No next track
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs()); // Position resets on previous
        assertEquals(Main.State.STOPPED, player.getState()); // State resets on previous

        assertFalse(player.previous()); // No previous track
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(120);
        assertEquals(100, player.getVolume()); // Clamped to max
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume()); // Clamped to min
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume()); // Volume was set to 0 when muted
        assertEquals(0, player.getEffectiveVolume());
    }
}