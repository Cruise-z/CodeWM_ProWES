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

        player.tick(1500);
        assertEquals(1500, player.getPositionMs());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.tick(1000); // Should not advance position while paused
        assertEquals(1500, player.getPositionMs());

        player.play();
        player.tick(1000);
        assertEquals(2500, player.getPositionMs());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testSeek() {
        player.play();
        player.tick(1000);

        player.seek(2000);
        assertEquals(2000, player.getPositionMs());

        player.seek(-1000);
        assertEquals(0L, player.getPositionMs());

        player.seek(5000);
        assertEquals(3000, player.getPositionMs()); // End of first track
    }

    @Test
    public void testNextPrevious() {
        player.play();
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(track2, player.getCurrentTrack());

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(track1, player.getCurrentTrack());

        assertFalse(player.previous()); // Already at the first track
        assertEquals(0, player.getCurrentIndex());

        assertFalse(player.next());
        assertFalse(player.next()); // Reached the end of the playlist
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(110);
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
    public void testMainEntryPoint() {
        // Main.main does not return any value, but we can verify the internal state changes
        Main.main(new String[0]);
        // Since Main.main does not modify any global state, this test is more about ensuring it runs without exceptions
    }
}