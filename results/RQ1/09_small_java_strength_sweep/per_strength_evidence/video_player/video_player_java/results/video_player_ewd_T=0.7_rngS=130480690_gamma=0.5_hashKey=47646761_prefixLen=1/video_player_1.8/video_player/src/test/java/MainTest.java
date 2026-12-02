
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerPlayPauseStop() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 5000);
        playlist.add(track1);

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
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 5000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);
        player.play();

        player.tick(1000);
        assertEquals(1000L, player.getPositionMs());

        player.tick(4000);
        assertEquals(5000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 5000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 3000);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);

        player.seek(6000);
        assertEquals(0L, player.getPositionMs());

        player.play();
        player.tick(2000);

        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(3000L, player.getDurationMs());

        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(5000L, player.getDurationMs());

        assertFalse(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerVolumeAndMute() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 5000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);

        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.mute();
        assertEquals(75, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.unmute();
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }
}