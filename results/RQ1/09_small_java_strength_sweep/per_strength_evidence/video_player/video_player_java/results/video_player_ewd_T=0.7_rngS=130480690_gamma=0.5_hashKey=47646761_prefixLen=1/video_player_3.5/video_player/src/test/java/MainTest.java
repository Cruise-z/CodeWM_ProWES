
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
        assertEquals(0L, player.getPositionMs());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(0L, player.getPositionMs());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testPlayerTickProgression() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 5000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);
        assertEquals(0L, player.getPositionMs());

        player.play();
        assertEquals(0L, player.getPositionMs());

        player.tick(1000);
        assertEquals(1000L, player.getPositionMs());

        player.tick(4000);
        assertEquals(5000L, player.getPositionMs());

        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerSeekAndClamping() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 5000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);
        assertEquals(0L, player.getPositionMs());

        player.seek(2000);
        assertEquals(2000L, player.getPositionMs());

        player.seek(-1000);
        assertEquals(0L, player.getPositionMs());

        player.seek(6000);
        assertEquals(5000L, player.getPositionMs());

        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerNextPrevious() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 5000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 5000);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        assertEquals(-1, player.getCurrentIndex());

        player.play();
        assertEquals(0, player.getCurrentIndex());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());

        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals("Demo Track 2", player.getCurrentTrack().getTitle());

        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());

        player.seek(player.getDurationMs());
        assertEquals(0L, player.getPositionMs());

        assertFalse(player.next());
        assertEquals(0, player.getCurrentIndex());

        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());

        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerVolumeMute() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 5000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.unmute();
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.setVolume(0);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.unmute();
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        assertEquals(Main.State.STOPPED, player.getState());
    }
}