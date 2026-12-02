import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        // Initialize playlist and add tracks
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));

        // Initialize player with the playlist
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        // Play the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick the player to progress
        player.tick(1500);
        assertEquals(1500, player.getPositionMs());

        // Pause the player
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Tick the player again, position should not change
        player.tick(1500);
        assertEquals(1500, player.getPositionMs());

        // Resume playing the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Stop the player
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        // Seek to a valid position within the first track
        player.seek(2000);
        assertEquals(2000, player.getPositionMs());

        // Seek to a position beyond the duration of the first track, should clamp to the duration
        player.seek(4000);
        assertEquals(3000, player.getPositionMs());

        // Seek to a negative position, should clamp to 0
        player.seek(-1000);
        assertEquals(0, player.getPositionMs());

        // Move to the next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Move back to the previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Try moving to the previous track when already at the first track
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Try moving to the next track when already at the last track
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testVolumeControl() {
        // Set volume to a valid level
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume to a level above maximum, should clamp to 100
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Set volume to a level below minimum, should clamp to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Mute the player, effective volume should be 0
        player.setVolume(50);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player, effective volume should be the set volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}