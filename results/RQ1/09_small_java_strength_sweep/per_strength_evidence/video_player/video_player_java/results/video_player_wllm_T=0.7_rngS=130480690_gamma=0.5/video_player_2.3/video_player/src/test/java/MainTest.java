import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testPlayPauseStop() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000L));
        Main.Player player = new Main.Player(playlist);

        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(-1, player.getCurrentIndex());
    }

    @Test
    public void testTickProgression() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000L));
        Main.Player player = new Main.Player(playlist);

        player.play();
        player.tick(500L);
        assertEquals(500L, player.getPositionMs());
        player.tick(500L);
        assertEquals(1000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState()); // Should be stopped at the end of the track
    }

    @Test
    public void testSeekClamping() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000L));
        Main.Player player = new Main.Player(playlist);

        player.play();
        assertEquals(0L, player.seek(-100L));
        assertEquals(0L, player.getPositionMs());
        assertEquals(1000L, player.seek(2000L));
        assertEquals(1000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState()); // Should be stopped at the end of the track
    }

    @Test
    public void testNavigationBounds() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000L));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000L));
        Main.Player player = new Main.Player(playlist);

        assertFalse(player.previous()); // Cannot go previous from initial state

        player.play();
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());

        assertFalse(player.previous()); // Cannot go previous beyond bounds

        player.next();
        player.next();
        assertFalse(player.next()); // Cannot go next beyond bounds
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000L));
        Main.Player player = new Main.Player(playlist);

        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}