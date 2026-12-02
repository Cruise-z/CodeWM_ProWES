import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerPlayPauseStop() {
        // Arrange
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);

        // Act & Assert
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testPlayerTickProgression() {
        // Arrange
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);

        // Act & Assert
        player.play();
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        player.tick(500);
        assertEquals(1000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState()); // Auto-stops at end-of-track
    }

    @Test
    public void testPlayerSeekAndNavigation() {
        // Arrange
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        playlist.add(track1);
        playlist.add(track2);
        Main.Player player = new Main.Player(playlist);

        // Act & Assert - Seek within bounds
        player.seek(500);
        assertEquals(500L, player.getPositionMs());

        // Act & Assert - Seek beyond upper bound
        player.seek(2000);
        assertEquals(1000L, player.getPositionMs());

        // Act & Assert - Seek beyond lower bound
        player.seek(-100);
        assertEquals(0L, player.getPositionMs());

        // Act & Assert - Next track
        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(track2, player.getCurrentTrack());

        // Act & Assert - Previous track
        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(track1, player.getCurrentTrack());

        // Act & Assert - Try to navigate beyond bounds
        assertFalse(player.previous());
        assertFalse(player.next());
        assertFalse(player.next());
    }

    @Test
    public void testPlayerVolumeAndMute() {
        // Arrange
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);

        // Act & Assert - Set volume within bounds
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Act & Assert - Set volume above upper bound
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Act & Assert - Set volume below lower bound
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Act & Assert - Mute and check effective volume
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Act & Assert - Unmute and check effective volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }
}