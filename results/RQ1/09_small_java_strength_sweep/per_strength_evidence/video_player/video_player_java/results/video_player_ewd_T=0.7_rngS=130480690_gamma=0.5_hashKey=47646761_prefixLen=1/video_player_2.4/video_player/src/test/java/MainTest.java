
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerStateTransitions() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        Main.Player player = new Main.Player(playlist);

        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerTickProgression() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        Main.Player player = new Main.Player(playlist);
        player.play();
        assertEquals(0L, player.getPositionMs());

        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        player.tick(600);
        assertEquals(1000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigationBounds() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));

        Main.Player player = new Main.Player(playlist);

        assertEquals(0L, player.seek(-100)); // Clamp to 0
        assertEquals(0L, player.getPositionMs());

        assertEquals(1000L, player.seek(1500)); // Clamp to track duration
        assertEquals(1000L, player.getPositionMs());

        assertEquals(false, player.next()); // Already at last track
        assertEquals(1000L, player.getPositionMs());

        assertEquals(true, player.previous()); // Navigate to previous track
        assertEquals(0L, player.getPositionMs());

        assertEquals(false, player.previous()); // Already at first track
        assertEquals(0L, player.getPositionMs());

        assertEquals(true, player.next());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        Main.Player player = new Main.Player(playlist);

        assertEquals(50, player.getVolume()); // Default volume

        assertEquals(0, player.setVolume(-10)); // Clamp to 0
        assertEquals(0, player.getVolume());

        assertEquals(0, player.setVolume(110)); // Clamp to 100
        assertEquals(100, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}