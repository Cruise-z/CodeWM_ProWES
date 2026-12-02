import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        // Initialize playlist and player before each test
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));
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
        player.tick(1000); // Position should not change while paused
        assertEquals(1500, player.getPositionMs());

        player.play();
        player.tick(1000);
        assertEquals(2500, player.getPositionMs());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        player.seek(2000);
        assertEquals(2000, player.getPositionMs());

        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        player.seek(3500); // Seek beyond track duration should clamp to duration
        assertEquals(3000, player.getPositionMs());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(50);
        assertEquals(50, player.getVolume());

        player.setVolume(150); // Volume should clamp to 100
        assertEquals(100, player.getVolume());

        player.setVolume(-10); // Volume should clamp to 0
        assertEquals(0, player.getVolume());

        player.setVolume(75);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    public void testEndOfTrackBehavior() {
        player.seek(2500);
        player.play();
        player.tick(600); // Should stop at end of track
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(3000, player.getPositionMs());
    }
}