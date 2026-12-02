import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        // Initialize a playlist with some tracks
        playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("1", "Song 1", 3000);
        MediaTrack track2 = new MediaTrack("2", "Song 2", 4000);
        playlist.add(track1);
        playlist.add(track2);

        // Initialize a player with the playlist
        player = new Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        // Initially player is stopped
        assertEquals(State.STOPPED, player.getState());

        // Play the player
        player.play();
        assertEquals(State.PLAYING, player.getState());

        // Pause the player
        player.pause();
        assertEquals(State.PAUSED, player.getState());

        // Stop the player
        player.stop();
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testTickProgression() {
        // Play the player
        player.play();

        // Tick 1500ms
        player.tick(1500);
        assertEquals(1500, player.getPositionMs());

        // Tick another 1500ms, should reach end of track and stop
        player.tick(1500);
        assertEquals(3000, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());

        // Reset position and play again
        player.stop();
        player.play();
        player.tick(2000);

        // Seek to 2500ms and play
        player.seek(2500);
        assertEquals(2500, player.getPositionMs());
        player.play();

        // Tick 1000ms, should reach end of track and stop
        player.tick(1000);
        assertEquals(3000, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigation() {
        // Seek to 2500ms in the first track
        player.seek(2500);
        assertEquals(2500, player.getPositionMs());

        // Seek beyond the track duration should clamp to the end
        player.seek(5000);
        assertEquals(3000, player.getPositionMs());

        // Seek to negative value should clamp to 0
        player.seek(-1000);
        assertEquals(0, player.getPositionMs());

        // Move to next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());

        // Move to previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());

        // Attempt to move to previous track when already at the first track
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());

        // Attempt to move to next track when already at the last track
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        // Set volume to 75
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Volume should clamp to 100 if set too high
        player.setVolume(120);
        assertEquals(100, player.getVolume());

        // Volume should clamp to 0 if set too low
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Mute the player
        player.unmute(); // Ensure unmuted first
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume()); // Default volume is 50

        // Mute and check effective volume
        player.setVolume(75);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        // Unmute and check effective volume
        player.unmute();
        assertEquals(75, player.getEffectiveVolume());
    }
}