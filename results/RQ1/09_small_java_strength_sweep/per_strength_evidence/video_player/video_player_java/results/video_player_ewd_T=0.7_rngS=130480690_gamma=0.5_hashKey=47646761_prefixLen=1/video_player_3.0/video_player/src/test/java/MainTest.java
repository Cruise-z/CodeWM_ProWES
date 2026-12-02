
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerPlayPauseStop() {
        Main.Playlist pl = new Main.Playlist();
        Main.MediaTrack t1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        pl.add(t1);

        Main.Player player = new Main.Player(pl);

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
        Main.Playlist pl = new Main.Playlist();
        Main.MediaTrack t1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        pl.add(t1);

        Main.Player player = new Main.Player(pl);

        player.play();
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        player.tick(600);
        assertEquals(1000, player.getPositionMs()); // Clamped at duration
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerSeekAndNavigation() {
        Main.Playlist pl = new Main.Playlist();
        Main.MediaTrack t1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack t2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        pl.add(t1);
        pl.add(t2);

        Main.Player player = new Main.Player(pl);

        player.seek(500);
        assertEquals(0, player.getPositionMs()); // Seek when stopped

        player.play();
        player.seek(1500);
        assertEquals(1000, player.getPositionMs()); // Seek to exact duration
        assertEquals(Main.State.STOPPED, player.getState()); // Automatically stopped

        player.next();
        assertEquals(0, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());

        player.previous();
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());

        assertFalse(player.previous()); // Already at the start
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerVolumeAndMute() {
        Main.Playlist pl = new Main.Playlist();
        Main.MediaTrack t1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        pl.add(t1);

        Main.Player player = new Main.Player(pl);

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

        player.setVolume(90);
        assertEquals(90, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.unmute();
        assertEquals(90, player.getVolume());
        assertEquals(90, player.getEffectiveVolume());
        assertFalse(player.isMuted());
    }
}