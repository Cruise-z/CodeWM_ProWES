
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerPlayPauseStop() {
        Main.Playlist pl = new Main.Playlist();
        pl.add(new Main.MediaTrack("t1", "Demo", 1000));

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
        pl.add(new Main.MediaTrack("t1", "Demo", 1000));

        Main.Player player = new Main.Player(pl);

        player.play();
        assertEquals(0L, player.getPositionMs());

        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        player.tick(600);
        assertEquals(1000L, player.getPositionMs()); // Clamped at duration
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerSeekAndNavigation() {
        Main.Playlist pl = new Main.Playlist();
        pl.add(new Main.MediaTrack("t1", "Demo1", 1000));
        pl.add(new Main.MediaTrack("t2", "Demo2", 2000));

        Main.Player player = new Main.Player(pl);

        player.seek(500);
        assertEquals(0L, player.getPositionMs()); // Seek when stopped

        player.play();
        assertEquals(0L, player.getPositionMs());

        player.seek(1500);
        assertEquals(1000L, player.getPositionMs()); // Seek to next track's start

        player.tick(500);
        assertEquals(1500L, player.getPositionMs());

        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(2000L, player.getDurationMs());

        assertFalse(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(0L, player.getDurationMs());

        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(1000L, player.getDurationMs());

        assertFalse(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(0L, player.getDurationMs());
    }

    @Test
    public void testPlayerVolumeAndMute() {
        Main.Playlist pl = new Main.Playlist();
        pl.add(new Main.MediaTrack("t1", "Demo", 1000));

        Main.Player player = new Main.Player(pl);

        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-5);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.unmute();
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }
}