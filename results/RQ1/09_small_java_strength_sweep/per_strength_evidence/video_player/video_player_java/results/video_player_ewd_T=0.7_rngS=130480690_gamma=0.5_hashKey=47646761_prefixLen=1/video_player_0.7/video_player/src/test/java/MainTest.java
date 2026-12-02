import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        // Initialize a playlist and add tracks
        playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("1", "Demo Track 1", 5000);
        MediaTrack track2 = new MediaTrack("2", "Demo Track 2", 7000);
        playlist.add(track1);
        playlist.add(track2);

        // Initialize a player with the playlist
        player = new Player(playlist);
    }

    @Test
    public void testPlayerStateMachine() {
        // Test play, pause, resume, stop
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(2000);
        assertEquals(2000, player.getPositionMs());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.tick(1000); // Should not progress while paused
        assertEquals(2000, player.getPositionMs());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(3000);
        assertEquals(5000, player.getPositionMs()); // Reached end of track
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigation() {
        // Test seek within track bounds
        player.play();
        player.seek(1000);
        assertEquals(1000, player.getPositionMs());
        player.tick(4000);
        assertEquals(5000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Test next track
        player.next();
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        MediaTrack currentTrack = player.getCurrentTrack();
        assertNotNull(currentTrack);
        assertEquals("Demo Track 2", currentTrack.getTitle());

        // Test previous track
        player.previous();
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        currentTrack = player.getCurrentTrack();
        assertNotNull(currentTrack);
        assertEquals("Demo Track 1", currentTrack.getTitle());

        // Test invalid navigation
        assertFalse(player.previous()); // Already at the first track
        assertFalse(player.next()); // Already at the last track
    }

    @Test
    public void testVolumeControl() {
        // Test volume setting and clamping
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        player.setVolume(150); // Clamp to max
        assertEquals(100, player.getVolume());
        player.setVolume(-10); // Clamp to min
        assertEquals(0, player.getVolume());

        // Test mute and unmute
        player.setVolume(50);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}