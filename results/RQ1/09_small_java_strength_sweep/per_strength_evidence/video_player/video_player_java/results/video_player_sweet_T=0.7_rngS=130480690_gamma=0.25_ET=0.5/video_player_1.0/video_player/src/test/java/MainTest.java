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
        assertEquals(1000, player.getDurationMs());

        player.tick(600); // This should stop the player at the end of the track
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        player.tick(1000);
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigation() {
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        player.seek(-100); // Seek below zero
        assertEquals(0, player.getPositionMs());

        player.seek(1500); // Seek beyond track duration
        assertEquals(1000, player.getPositionMs());

        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        assertFalse(player.previous()); // Attempt to go before the first track
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.setVolume(-10); // Volume below minimum
        assertEquals(0, player.getVolume());

        player.setVolume(120); // Volume above maximum
        assertEquals(100, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}