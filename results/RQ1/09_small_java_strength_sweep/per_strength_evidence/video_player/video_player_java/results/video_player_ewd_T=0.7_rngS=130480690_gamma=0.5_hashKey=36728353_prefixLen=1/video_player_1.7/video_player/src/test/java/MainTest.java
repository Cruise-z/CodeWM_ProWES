import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(1000);
        assertEquals(1000, player.getPositionMs());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.tick(500);
        assertEquals(1000, player.getPositionMs()); // Position should not change when paused

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs()); // Position resets to 0 when stopped
    }

    @Test
    public void testSeek() {
        player.play();
        player.tick(1500);

        player.seek(2000);
        assertEquals(2000, player.getPositionMs());

        player.seek(4000); // Seek beyond track duration
        assertEquals(3000, player.getPositionMs()); // Should clamp to track duration

        player.seek(-1000); // Seek below 0
        assertEquals(0, player.getPositionMs()); // Should clamp to 0
    }

    @Test
    public void testNavigation() {
        player.play();
        player.tick(2000);

        assertTrue(player.next());
        assertEquals(0, player.getPositionMs()); // Position resets when changing track
        assertEquals(1, player.getCurrentIndex());
        assertEquals("Demo Track 2", player.getCurrentTrack().getTitle());

        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs()); // Position resets when changing track
        assertEquals(0, player.getCurrentIndex());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());

        assertFalse(player.previous()); // No previous track
        assertEquals(0, player.getPositionMs()); // Position remains unchanged
        assertEquals(0, player.getCurrentIndex());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());

        assertTrue(player.next());
        assertTrue(player.next()); // Move to the second track again

        assertFalse(player.next()); // No next track
        assertEquals(0, player.getPositionMs()); // Position remains unchanged
        assertEquals(1, player.getCurrentIndex());
        assertEquals("Demo Track 2", player.getCurrentTrack().getTitle());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(150); // Volume above maximum
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10); // Volume below minimum
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // Effective volume is 0 when muted

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume()); // Volume was set to 0 when it went below minimum
        assertEquals(0, player.getEffectiveVolume());
    }
}