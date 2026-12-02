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
    public void testTick() {
        player.play();
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        player.tick(1500);
        assertEquals(2000, player.getPositionMs()); // Should stop at end of track

        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeek() {
        player.play();
        player.seek(1500);
        assertEquals(1500, player.getPositionMs());

        player.seek(2500); // Beyond track duration
        assertEquals(2000, player.getPositionMs());

        player.seek(-100); // Below zero
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testNextPrevious() {
        player.play();
        assertTrue(player.next());
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());

        assertTrue(player.previous());
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());

        assertFalse(player.previous()); // Cannot go before first track

        player.next();
        player.next();
        assertFalse(player.next()); // Cannot go past last track
    }

    @Test
    public void testVolumeAndMute() {
        player.setVolume(50);
        assertEquals(50, player.getVolume());

        player.setVolume(150); // Above max volume
        assertEquals(100, player.getVolume());

        player.setVolume(-10); // Below min volume
        assertEquals(0, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume()); // Volume was set to 0 earlier
    }

    @Test
    public void testMainEntry() {
        // This test ensures that Main.main runs deterministically and returns cleanly
        Main.main(new String[]{});
        // No assertion needed as the main method should not throw any exceptions and return cleanly
    }
}