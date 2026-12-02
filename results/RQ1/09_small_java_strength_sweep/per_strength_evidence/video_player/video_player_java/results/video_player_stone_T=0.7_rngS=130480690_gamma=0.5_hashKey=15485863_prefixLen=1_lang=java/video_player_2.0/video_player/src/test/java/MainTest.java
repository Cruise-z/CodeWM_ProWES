import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerPlayAndPause() {
        // Create a playlist and player
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);

        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play the track
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause the track
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
    }

    @Test
    public void testPlayerTickProgression() {
        // Create a playlist and player
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);

        // Play the track
        player.play();

        // Advance playback by 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Advance playback by another 600ms, should reach the end
        player.tick(600);
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerSeekAndNavigation() {
        // Create a playlist and player
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 1500);
        playlist.add(track1);
        playlist.add(track2);
        Main.Player player = new Main.Player(playlist);

        // Seek to 750ms in the first track
        player.seek(750);
        assertEquals(750, player.getPositionMs());

        // Move to the next track
        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move to the previous track
        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerVolumeAndMute() {
        // Create a playlist and player
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);

        // Set volume to 75
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume to 110 (should clamp to 100)
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Set volume to -10 (should clamp to 0)
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
    }
}