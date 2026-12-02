import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private MediaTrack track1;
    private MediaTrack track2;
    private Player player;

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
    public void testMainFunctionality() {
        player.play();
        player.tick(1500);
        assertEquals(1500, player.getPositionMs());
        assertEquals(track1, player.getCurrentTrack());

        player.next();
        assertEquals(0, player.getPositionMs());
        assertEquals(track2, player.getCurrentTrack());

        player.seek(1000);
        assertEquals(1000, player.getPositionMs());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekBounds() {
        player.play();
        player.seek(-1000);  // Below lower bound
        assertEquals(0, player.getPositionMs());

        player.seek(5000);  // Above upper bound
        assertEquals(3000, player.getPositionMs());  // Track 1 duration
    }

    @Test
    public void testNavigation() {
        assertFalse(player.previous());  // Can't go previous from first track

        player.next();
        assertTrue(player.getCurrentTrack() == track2);  // Moved to second track

        player.next();
        assertFalse(player.getCurrentTrack() == track2);  // Can't go next past last track

        player.previous();
        assertTrue(player.getCurrentTrack() == track1);  // Moved back to first track
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(150);  // Above upper bound
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10);  // Below lower bound
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }
}