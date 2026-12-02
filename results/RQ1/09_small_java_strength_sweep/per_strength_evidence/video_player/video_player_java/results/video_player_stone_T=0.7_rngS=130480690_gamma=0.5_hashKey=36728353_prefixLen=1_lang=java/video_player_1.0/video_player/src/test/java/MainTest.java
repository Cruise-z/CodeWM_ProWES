import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testPlayPauseStop() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        Main.Player player = new Main.Player(playlist);

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testTickProgression() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        Main.Player player = new Main.Player(playlist);

        player.play();
        player.tick(1000);
        assertEquals(1000, player.getPositionMs());

        player.tick(2000);
        assertEquals(3000, player.getPositionMs()); // Reached end of track
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));
        Main.Player player = new Main.Player(playlist);

        player.seek(2500);
        assertEquals(2500, player.getPositionMs());

        player.seek(-1000); // Should clamp to 0
        assertEquals(0, player.getPositionMs());

        player.seek(4000); // Should clamp to 3000 (duration of track 1)
        assertEquals(3000, player.getPositionMs());

        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(4000, player.getDurationMs());

        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(3000, player.getDurationMs());

        assertFalse(player.previous()); // Should not go before first track
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeAndMute() {
        Main.Player player = new Main.Player(new Main.Playlist());

        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.setVolume(-10); // Should clamp to 0
        assertEquals(0, player.getVolume());

        player.setVolume(120); // Should clamp to 100
        assertEquals(100, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}