import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerPlayAndPause() {
        // Create a playlist
        Main.Playlist playlist = new Main.Playlist();

        // Add media tracks to the playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 1500);
        playlist.add(track1);
        playlist.add(track2);

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Initial state check
        assertEquals(Main.State.STOPPED, player.getState());

        // Play the playlist
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause the playlist
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Play after pause
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
    }

    @Test
    public void testPlayerTickProgression() {
        // Create a playlist
        Main.Playlist playlist = new Main.Playlist();

        // Add media tracks to the playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Play the playlist
        player.play();

        // Advance the playback by 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Advance the playback beyond track duration
        player.tick(600);
        assertEquals(1000, player.getPositionMs()); // Clamps at track duration
        assertEquals(Main.State.STOPPED, player.getState()); // Auto-stops at end-of-track
    }

    @Test
    public void testPlayerSeekNavigation() {
        // Create a playlist
        Main.Playlist playlist = new Main.Playlist();

        // Add media tracks to the playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 1500);
        playlist.add(track1);
        playlist.add(track2);

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Seek to middle of the first track
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek beyond duration clamps at 1000ms
        player.seek(1100);
        assertEquals(1000, player.getPositionMs());

        // Next track
        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Previous track
        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Previous track at first track does nothing
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testPlayerVolumeMuteControl() {
        // Create a playlist
        Main.Playlist playlist = new Main.Playlist();

        // Add media tracks to the playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Set volume and check
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Set volume out of bounds clamps at 100
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Set volume out of lower bound clamps at 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume()); // Volume was previously clamped to 0

        // Set a new volume and check effective volume
        player.setVolume(50);
        assertEquals(50, player.getEffectiveVolume());

        // Mute and check effective volume
        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        // Unmute and check effective volume
        player.unmute();
        assertEquals(50, player.getEffectiveVolume());
    }
}