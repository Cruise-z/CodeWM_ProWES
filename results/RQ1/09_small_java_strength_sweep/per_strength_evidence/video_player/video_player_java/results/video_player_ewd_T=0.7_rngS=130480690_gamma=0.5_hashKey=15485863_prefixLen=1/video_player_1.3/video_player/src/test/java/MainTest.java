import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerPlayPauseStop() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        Main.Player player = new Main.Player(playlist);

        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(1500);
        assertEquals(1500, player.getPositionMs());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.tick(1000);
        assertEquals(1500, player.getPositionMs()); // Position should not change when paused

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(1000);
        assertEquals(2500, player.getPositionMs());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testPlayerSeek() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        Main.Player player = new Main.Player(playlist);

        player.play();
        player.tick(1500);
        assertEquals(1500, player.getPositionMs());

        player.seek(2000);
        assertEquals(2000, player.getPositionMs());

        player.seek(-1000);
        assertEquals(0, player.getPositionMs());

        player.seek(4000);
        assertEquals(3000, player.getPositionMs());
    }

    @Test
    public void testPlayerNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));
        Main.Player player = new Main.Player(playlist);

        assertFalse(player.previous()); // Cannot go previous on first track
        assertEquals(0, player.getCurrentIndex());

        player.next();
        assertTrue(player.next()); // Move to second track
        assertEquals(1, player.getCurrentIndex());

        assertFalse(player.next()); // Cannot go next beyond last track
        assertEquals(1, player.getCurrentIndex());

        player.previous();
        assertTrue(player.previous()); // Move to first track
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testPlayerVolumeMute() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        Main.Player player = new Main.Player(playlist);

        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(110); // Clamped to 100
        assertEquals(100, player.getVolume());

        player.setVolume(-10); // Clamped to 0
        assertEquals(0, player.getVolume());
    }

    @Test
    public void testMainDemoWiring() {
        Main.main(new String[0]); // Just ensure it runs without exceptions
    }
}