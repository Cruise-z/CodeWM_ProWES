import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testPlayerPlayPauseStop() {
        // Arrange
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        Main.Player player = new Main.Player(playlist);

        // Act & Assert
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(1500);
        assertEquals(1500L, player.getPositionMs());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.tick(1500);
        assertEquals(1500L, player.getPositionMs()); // Position should not change when paused
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(1500);
        assertEquals(3000L, player.getPositionMs());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testPlayerSeek() {
        // Arrange
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        Main.Player player = new Main.Player(playlist);
        player.play();

        // Act & Assert
        player.seek(2000L);
        assertEquals(2000L, player.getPositionMs());
        player.seek(-1L);
        assertEquals(0L, player.getPositionMs());
        player.seek(5000L);
        assertEquals(3000L, player.getPositionMs());
    }

    @Test
    public void testPlayerNavigation() {
        // Arrange
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));
        Main.Player player = new Main.Player(playlist);

        // Act & Assert
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        player.stop();
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testPlayerVolumeControl() {
        // Arrange
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        Main.Player player = new Main.Player(playlist);

        // Act & Assert
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        player.setVolume(110);
        assertEquals(100, player.getVolume());
    }
}