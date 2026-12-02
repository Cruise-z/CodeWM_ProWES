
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
        track1 = new Main.MediaTrack("track1", "First Track", 3000);
        track2 = new Main.MediaTrack("track2", "Second Track", 4000);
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
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testTickProgression() {
        player.play();
        player.tick(1500);
        assertEquals(1500L, player.getPositionMs());
        player.tick(2000);
        assertEquals(3000L, player.getPositionMs()); // Should not exceed track duration
        assertEquals(Main.State.STOPPED, player.getState()); // Should stop after track ends
    }

    @Test
    public void testSeekClamping() {
        player.play();
        player.seek(2500);
        assertEquals(2500L, player.getPositionMs());
        player.seek(-1000);
        assertEquals(0L, player.getPositionMs());
        player.seek(5000);
        assertEquals(3000L, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        player.next();
        assertEquals(1, player.getCurrentIndex());
        player.next();
        assertEquals(1, player.getCurrentIndex()); // Should not go past last track
        player.previous();
        assertEquals(0, player.getCurrentIndex());
        player.previous();
        assertEquals(0, player.getCurrentIndex()); // Should not go before first track
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntryPoint() {
        Main.main(new String[]{});
        // This test ensures that Main.main runs without exceptions and returns cleanly
    }
}