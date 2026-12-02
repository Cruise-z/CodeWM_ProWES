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
        track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
    }

    @Test
    public void testMainEntryPoint() {
        // Since Main.main does not have any observable side-effects, we just invoke it.
        Main.main(new String[]{});
    }

    @Test
    public void testPlaybackStateMachine() {
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        player.tick(600); // This should reach end of track and stop
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigation() {
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        player.seek(-100); // Should clamp to 0
        assertEquals(0, player.getPositionMs());

        player.seek(1500); // Should clamp to duration (1000)
        assertEquals(1000, player.getPositionMs());

        assertTrue(player.next()); // Move to next track
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        assertFalse(player.next()); // Cannot move past last track

        assertTrue(player.previous()); // Move back to previous track
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        assertFalse(player.previous()); // Cannot move before first track
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(-10); // Should clamp to 0
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(110); // Should clamp to 100
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}