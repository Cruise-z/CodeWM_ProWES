import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        // Create a playlist and add tracks
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));

        // Create a player with the playlist
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayerPlayPauseStop() {
        // Start playing
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick to simulate playback
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Pause the player
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(500, player.getPositionMs());

        // Continue playing
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(500, player.getPositionMs());

        // Tick to simulate more playback
        player.tick(500);
        assertEquals(1000, player.getPositionMs());

        // Stop the player
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testPlayerSeekAndNavigation() {
        // Start playing
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Seek to position within the track
        player.seek(750);
        assertEquals(750, player.getPositionMs());

        // Seek to position before the track
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        // Seek to position after the track
        player.seek(1500);
        assertEquals(1000, player.getPositionMs());

        // Move to the next track
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());

        // Move to the next track again (should fail)
        assertFalse(player.next());
        assertEquals(0, player.getCurrentIndex());

        // Move to the previous track
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());

        // Move to the previous track again (should fail)
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testPlayerVolumeControl() {
        // Set volume
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Increase volume above maximum
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Decrease volume below minimum
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Mute the player
        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // Volume remains zero as it was muted

        // Adjust volume while muted
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(0, player.getEffectiveVolume()); // Effective volume still zero as player is muted

        // Unmute the player again
        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}