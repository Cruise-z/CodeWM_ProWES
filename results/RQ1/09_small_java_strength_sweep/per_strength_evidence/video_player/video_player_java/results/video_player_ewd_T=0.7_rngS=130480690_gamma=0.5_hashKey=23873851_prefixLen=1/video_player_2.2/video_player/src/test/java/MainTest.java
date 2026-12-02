import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMain() {
        // This test ensures that the main method runs without errors.
        // Since the main method is minimal and only sets up the player, this is a basic sanity check.
        Main.main(new String[]{});
    }

    @Test
    public void testPlayerStateTransitions() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);

        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play should transition to PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick should progress the position
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Pause should transition to PAUSED
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Tick should not progress the position while paused
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Play should resume playing from the current position
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick should progress the position again
        player.tick(500);
        assertEquals(1000L, player.getPositionMs());

        // Stop should reset position and set state to STOPPED
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testSeekClampingAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        player.play();

        // Seek should clamp to within the track duration
        player.seek(1500L);
        assertEquals(1000L, player.getPositionMs());

        player.seek(-100L);
        assertEquals(0L, player.getPositionMs());

        // Next should move to the next track and reset position
        assertTrue(player.next());
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(0L, player.getPositionMs());

        // Previous should move to the previous track and reset position
        assertTrue(player.previous());
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(0L, player.getPositionMs());

        // Previous at the first track should fail
        assertFalse(player.previous());
        assertEquals(track1, player.getCurrentTrack());

        // Next at the last track should fail
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(track2, player.getCurrentTrack());

        // Stop after reaching the last track
        player.tick(2500L);
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track);

        Main.Player player = new Main.Player(playlist);

        // Volume should be clamped between 0 and 100
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Mute should set effective volume to 0
        player.setVolume(50);
        player.mute();
        assertEquals(50, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute should restore the original volume
        player.unmute();
        assertEquals(50, player.getEffectiveVolume());

        // Muted flag should be correct
        assertTrue(player.isMuted());
        player.unmute();
        assertFalse(player.isMuted());
    }

    @Test
    public void testDeterministicClock() {
        Main.DeterministicClock clock = new Main.DeterministicClock();

        // Initial time should be 0
        assertEquals(0L, clock.now());

        // Advance time by 500ms
        clock.advance(500L);
        assertEquals(500L, clock.now());

        // Reset time should set it back to 0
        clock.reset();
        assertEquals(0L, clock.now());

        // Advance time by a negative value should not change the time
        clock.advance(-300L);
        assertEquals(0L, clock.now());

        // Advance time by multiple increments
        clock.advance(250L);
        clock.advance(250L);
        assertEquals(500L, clock.now());
    }

    @Test
    public void testMediaTrack() {
        Main.MediaTrack track = new Main.MediaTrack("track_id", "Sample Track", 3000L);

        // Verify getters
        assertNotNull(track.getId());
        assertNotNull(track.getTitle());
        assertNotNull(track.getDurationMs());

        assertEquals("track_id", track.getId());
        assertEquals("Sample Track", track.getTitle());
        assertEquals(3000L, track.getDurationMs());
    }

    @Test
    public void testPlaylist() {
        Main.Playlist playlist = new Main.Playlist();

        // Playlist should be empty initially
        assertEquals(0, playlist.size());

        // Add tracks and verify size and retrieval
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Track 1", 1000L);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Track 2", 2000L);

        playlist.add(track1);
        assertEquals(1, playlist.size());

        playlist.add(track2);
        assertEquals(2, playlist.size());

        assertEquals(track1, playlist.get(0));
        assertEquals(track2, playlist.get(1));

        // Verify all returns a copy of the track list
        List<Main.MediaTrack> tracks = playlist.all();
        assertEquals(2, tracks.size());
    }
}