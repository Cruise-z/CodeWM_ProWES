import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerPlayPauseStop() {
        // Arrange
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        Main.Player player = new Main.Player(playlist);

        // Act & Assert: Play
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Act & Assert: Pause
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Act & Assert: Stop
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testPlayerTickProgression() {
        // Arrange
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        Main.Player player = new Main.Player(playlist);
        player.play();

        // Act & Assert: Tick within track duration
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Act & Assert: Tick beyond track duration stops at end
        player.tick(2000);
        assertEquals(2000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerSeekNavigation() {
        // Arrange
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 3000));
        Main.Player player = new Main.Player(playlist);
        player.play();

        // Act & Assert: Seek within track bounds
        player.seek(1500);
        assertEquals(1500, player.getPositionMs());

        // Act & Assert: Seek beyond track bounds clamps to end
        player.seek(2500);
        assertEquals(2000, player.getPositionMs());

        // Act & Assert: Next track
        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(2, player.getCurrentIndex());

        // Act & Assert: Previous track
        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());

        // Act & Assert: Previous at first track does nothing
        assertFalse(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testPlayerVolumeMute() {
        // Arrange
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        Main.Player player = new Main.Player(playlist);

        // Act & Assert: Set volume within bounds
        player.setVolume(50);
        assertEquals(50, player.getVolume());

        // Act & Assert: Set volume below bounds clamps to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Act & Assert: Set volume above bounds clamps to 100
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Act & Assert: Mute sets effective volume to 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Act & Assert: Unmute restores effective volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}