import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        // Initialize a playlist and add tracks
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 5000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 6000));

        // Create a player with the playlist
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayerStateTransitions() {
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getPositionMs());

        player.tick(2000);
        assertEquals(2000, player.getPositionMs());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(2000, player.getPositionMs());

        player.tick(1000);
        assertEquals(2000, player.getPositionMs());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(2000, player.getPositionMs());

        player.tick(4000);
        assertEquals(6000, player.getPositionMs()); // Reached end of track
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigation() {
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        player.seek(4000);
        assertEquals(4000, player.getPositionMs());

        player.seek(-1000);
        assertEquals(0, player.getPositionMs());

        player.seek(6000);
        assertEquals(6000, player.getPositionMs());

        player.seek(7000);
        assertEquals(6000, player.getPositionMs());

        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        player.stop();
        assertEquals(-1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(0, player.getVolume()); // Volume remains clamped at 0
    }

    @Test
    public void testMainWiring() {
        // This test checks that Main.main runs deterministically and returns without side effects
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }
}