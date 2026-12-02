
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    void testPlayerStateTransitions() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack demoTrack1 = new Main.MediaTrack("t1", "Demo 1", 5000);
        Main.MediaTrack demoTrack2 = new Main.MediaTrack("t2", "Demo 2", 6000);
        playlist.add(demoTrack1);
        playlist.add(demoTrack2);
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
    void testPlayerTickProgression() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack demoTrack1 = new Main.MediaTrack("t1", "Demo 1", 5000);
        playlist.add(demoTrack1);
        Main.Player player = new Main.Player(playlist);

        assertEquals(0L, player.getPositionMs());
        assertEquals(0L, player.getDurationMs());

        player.play();
        assertEquals(0L, player.getPositionMs());

        long deltaMs = 2000;
        player.tick(deltaMs);
        assertEquals(deltaMs, player.getPositionMs());

        long remainingTime = player.getDurationMs() - player.getPositionMs();
        player.tick(remainingTime + 1000);
        assertEquals(player.getDurationMs(), player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testPlayerSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack demoTrack1 = new Main.MediaTrack("t1", "Demo 1", 5000);
        Main.MediaTrack demoTrack2 = new Main.MediaTrack("t2", "Demo 2", 6000);
        playlist.add(demoTrack1);
        playlist.add(demoTrack2);
        Main.Player player = new Main.Player(playlist);

        assertEquals(0, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());

        long seekTarget1 = 6000;
        assertEquals(seekTarget1, player.seek(seekTarget1));
        assertEquals(demoTrack1.getDurationMs(), player.getPositionMs());

        boolean successNext = player.next();
        assertTrue(successNext);
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());

        boolean successPrev = player.previous();
        assertTrue(successPrev);
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());

        successPrev = player.previous();
        assertFalse(successPrev);
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    void testPlayerVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack demoTrack1 = new Main.MediaTrack("t1", "Demo 1", 5000);
        playlist.add(demoTrack1);
        Main.Player player = new Main.Player(playlist);

        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(0);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(100);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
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

        player.setVolume(75);
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.unmute();
        assertEquals(75, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        assertEquals(75, player.getVolume());
    }
}