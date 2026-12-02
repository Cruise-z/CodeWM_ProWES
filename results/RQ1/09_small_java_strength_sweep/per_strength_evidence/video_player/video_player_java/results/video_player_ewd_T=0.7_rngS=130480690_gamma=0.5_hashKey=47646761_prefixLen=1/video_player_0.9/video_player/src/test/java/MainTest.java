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
    public void testPlayPauseStop() {
        player.play();
        assertEquals(State.PLAYING, player.getState());
        player.tick(2000); // Simulate 2 seconds of playback
        assertEquals(2000, player.getPositionMs());

        player.pause();
        assertEquals(State.PAUSED, player.getState());
        player.tick(1000); // Simulate another second, but paused
        assertEquals(2000, player.getPositionMs()); // Position should not change

        player.stop();
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        player.play();
        player.tick(2000); // Simulate 2 seconds of playback
        player.seek(4000); // Seek to 4 seconds into the track
        assertEquals(4000, player.getPositionMs());

        player.seek(-1000); // Seek to an invalid position (less than 0)
        assertEquals(0, player.getPositionMs());

        player.seek(6000); // Seek to an invalid position (greater than duration)
        assertEquals(5000, player.getPositionMs());

        assertTrue(player.next()); // Move to the next track
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        assertTrue(player.previous()); // Move to the previous track
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        assertFalse(player.previous()); // Try to move to the previous track again (should fail)
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        assertFalse(player.next()); // Move to the next track again (should fail)
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        player.stop();
        assertFalse(player.next()); // Try to move to the next track when stopped (should fail)
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        assertFalse(player.previous()); // Try to move to the previous track when stopped (should fail)
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume()); // Default volume is 50

        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.setVolume(-10); // Set volume to an invalid value (less than 0)
        assertEquals(0, player.getVolume());

        player.setVolume(120); // Set volume to an invalid value (greater than 100)
        assertEquals(100, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}