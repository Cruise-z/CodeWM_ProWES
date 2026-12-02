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

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testTickProgression() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000L));
        Main.Player player = new Main.Player(playlist);

        player.play();
        player.tick(500L);
        assertEquals(500L, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(600L);
        assertEquals(1000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekBounds() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000L));
        Main.Player player = new Main.Player(playlist);

        player.play();
        player.seek(500L);
        assertEquals(500L, player.getPositionMs());

        player.seek(2000L);
        assertEquals(1000L, player.getPositionMs()); // Clamped to duration

        player.seek(-100L);
        assertEquals(0L, player.getPositionMs()); // Clamped to 0
    }

    @Test
    public void testNavigationBounds() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000L));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000L));
        Main.Player player = new Main.Player(playlist);

        player.next();
        assertTrue(player.getCurrentIndex() == 0);
        assertEquals(Main.State.STOPPED, player.getState());

        player.next();
        assertTrue(player.getCurrentIndex() == 1);

        player.next();
        assertFalse(player.getCurrentIndex() == 2); // Stay on last track
        assertTrue(player.getCurrentIndex() == 1);

        player.previous();
        assertTrue(player.getCurrentIndex() == 0);

        player.previous();
        assertFalse(player.getCurrentIndex() == -1); // Stay on first track
        assertTrue(player.getCurrentIndex() == 0);
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000L));
        Main.Player player = new Main.Player(playlist);

        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(200);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }
}