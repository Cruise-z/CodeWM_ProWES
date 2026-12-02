import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testPlayerStateTransitions() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 1500);
        playlist.add(track1);
        playlist.add(track2);

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Initial state should be STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause the player
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Play the player again
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Stop the player
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testTickProgression() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Start playing
        player.play();

        // Advance position by 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Advance position by another 600ms (should clamp at 1000ms)
        player.tick(600);
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState()); // Should be stopped at the end of track
    }

    @Test
    void testSeekAndNavigation() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 1500);
        playlist.add(track1);
        playlist.add(track2);

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Start playing
        player.play();

        // Seek to position 500ms
        assertEquals(500, player.seek(500));

        // Seek beyond the duration should clamp at 1000ms
        assertEquals(1000, player.seek(2000));

        // Move to next track
        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(1500, player.getDurationMs());
        assertEquals(1, player.getCurrentIndex());

        // Move to previous track
        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());
        assertEquals(0, player.getCurrentIndex());

        // Move beyond the last track should stop the player
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move beyond the first track should stop the player
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testVolumeControl() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Initial volume should be 100
        assertEquals(100, player.getVolume());

        // Set volume to 50
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume below 0 should clamp to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Set volume above 100 should clamp to 100
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
    }
}