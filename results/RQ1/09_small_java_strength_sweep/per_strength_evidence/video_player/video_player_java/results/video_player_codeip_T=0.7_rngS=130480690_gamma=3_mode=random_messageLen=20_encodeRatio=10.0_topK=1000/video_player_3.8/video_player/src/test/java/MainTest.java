import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testPlayerStateMachine() {
        // Create playlist
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 5000));

        // Create player with playlist
        Main.Player player = new Main.Player(playlist);

        // Initial state check
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Play the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Simulate time passage
        player.tick(1000); // 1 second passes
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(1000, player.getPositionMs());

        // Pause the player
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(1000, player.getPositionMs());

        // Unpause the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(1000, player.getPositionMs());

        // Simulate time passage
        player.tick(1000); // Another second passes
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(2000, player.getPositionMs());

        // Stop the player
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigation() {
        // Create playlist
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 5000));

        // Create player with playlist
        Main.Player player = new Main.Player(playlist);
        player.play();

        // Seek within track
        player.seek(1000);
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(1000, player.getPositionMs());

        // Seek beyond track duration should clamp to duration
        player.seek(10000);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Play and go to the next track
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertTrue(player.next());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Go to the next track again (beyond playlist size)
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(playlist.size(), player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Go to the previous track
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Go to the previous track again (out of bounds)
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testVolumeControl() {
        // Create playlist
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 5000));

        // Create player with playlist
        Main.Player player = new Main.Player(playlist);

        // Initial volume check
        assertEquals(50, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Mute player
        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute player
        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume below range
        player.setVolume(-5);
        assertEquals(0, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Set volume within range
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume above range
        player.setVolume(105);
        assertEquals(100, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }

    @Test
    void testPlaylistManagement() {
        // Create playlist
        Main.Playlist playlist = new Main.Playlist();

        // Playlist should be empty
        assertEquals(0, playlist.size());
        assertTrue(playlist.all().isEmpty());
        assertThrows(IndexOutOfBoundsException.class, () -> playlist.get(0));
        assertThrows(IllegalArgumentException.class, () -> playlist.add(null));

        // Add media tracks to playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 5000);
        playlist.add(track1);
        playlist.add(track2);

        // Playlist should contain tracks
        assertEquals(2, playlist.size());
        assertEquals(track1, playlist.get(0));
        assertEquals(track2, playlist.get(1));

        // Get all tracks
        List<Main.MediaTrack> allTracks = playlist.all();
        assertEquals(2, allTracks.size());
        assertEquals(allTracks.get(0).getId(), track1.getId());
        assertEquals(allTracks.get(1).getId(), track2.getId());

        // Ensure tracks are immutable outside of playlist modification methods
        assertThrows(UnsupportedOperationException.class, () -> allTracks.add(track1));

        // Check duration and track retrieval of player with playlist
        Main.Player player = new Main.Player(playlist);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getDurationMs());
        assertNull(player.getCurrentTrack());

        // Play player to check duration and track
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(track1.getDurationMs(), player.getDurationMs());
        assertEquals(track1, player.getCurrentTrack());

        // Advance to the next track and verify details
        assertTrue(player.next());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(track2.getDurationMs(), player.getDurationMs());
        assertEquals(track2, player.getCurrentTrack());

        // Advance to the next track again (out of bounds)
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(playlist.size(), player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getDurationMs());
        assertNull(player.getCurrentTrack());

        // Go to the previous track and verify details
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(track1.getDurationMs(), player.getDurationMs());
        assertEquals(track1, player.getCurrentTrack());

        // Go to the previous track again (out of bounds)
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(track1.getDurationMs(), player.getDurationMs());
        assertEquals(track1, player.getCurrentTrack());
    }
}