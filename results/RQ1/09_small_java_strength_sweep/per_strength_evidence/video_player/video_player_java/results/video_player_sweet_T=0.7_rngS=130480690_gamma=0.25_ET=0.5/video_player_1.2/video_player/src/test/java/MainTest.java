import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        player = new Main.Player(playlist);
    }

    @Test
    public void testMainEntryPoint() {
        Main.main(new String[]{});
        // This test ensures that Main.main runs without exceptions and returns cleanly
    }

    @Test
    public void testPlaybackStateMachine() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(500);
        assertEquals(500, player.getPositionMs());

        player.tick(600); // This should reach the end of the track
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        player.tick(1500); // This should move to the next track and stop
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testSeekAndNavigation() {
        player.play();
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        player.seek(2000); // Seek beyond duration should clamp to duration
        assertEquals(1000, player.getPositionMs());

        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        assertFalse(player.previous()); // Cannot go previous from the first track
        assertEquals(0, player.getCurrentIndex());

        assertFalse(player.next()); // Cannot go next from the last track
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.setVolume(110); // Volume above max should clamp to max
        assertEquals(100, player.getVolume());

        player.setVolume(-10); // Volume below min should clamp to min
        assertEquals(0, player.getVolume());

        player.setVolume(50);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.unmute();
        assertEquals(50, player.getEffectiveVolume());
        assertFalse(player.isMuted());
    }
}