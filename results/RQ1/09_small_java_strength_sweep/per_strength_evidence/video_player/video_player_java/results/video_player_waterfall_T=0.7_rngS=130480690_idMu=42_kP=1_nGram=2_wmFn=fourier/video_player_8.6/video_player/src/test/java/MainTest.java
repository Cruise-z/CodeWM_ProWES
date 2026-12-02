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

        // Play again
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Stop the player
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testTickDrivenProgression() {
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
        assertEquals(Main.State.STOPPED, player.getState()); // Should be stopped at the end of the track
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

        // Seek beyond the duration should clamp at the duration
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

        // Move to previous track when already at the first track
        assertFalse(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    void testVolumeControl() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Initial volume should be 50
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume to 75
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Mute the player
        player.mute();
        assertEquals(75, player.getVolume());
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume to a value outside the range [0, 100]
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}