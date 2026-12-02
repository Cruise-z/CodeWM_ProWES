import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainBootstrap() {
        // This test ensures that the main method runs without errors and returns cleanly
        Main.main(new String[]{});
    }

    @Test
    public void testPlayerStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);

        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Start playing the track
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick the player for 500 milliseconds
        player.tick(500);
        assertEquals(500L, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick the player for another 600 milliseconds, which should stop the track
        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000L, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        Main.Player player = new Main.Player(playlist);

        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Start playing the track
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Seek to a valid position
        player.seek(500L);
        assertEquals(500L, player.getPositionMs());

        // Seek to a position greater than the track duration, should clamp to the duration
        player.seek(2000L);
        assertEquals(1000L, player.getPositionMs());

        // Seek to a negative position, should clamp to 0
        player.seek(-500L);
        assertEquals(0L, player.getPositionMs());

        // Go to the next track
        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(2, playlist.get(player.getCurrentIndex()).getDurationMs());

        // Go to the previous track
        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(1, playlist.get(player.getCurrentIndex()).getDurationMs());

        // Try to go previous when already on the first track
        assertFalse(player.previous());
        assertEquals(0L, player.getPositionMs());

        // Try to go next when already on the last track
        player.next();
        player.next();
        assertFalse(player.next());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);

        // Initial volume should be 50
        assertEquals(50, player.getVolume());

        // Set volume to a valid level
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Set volume to a value greater than 100, should clamp to 100
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Set volume to a value less than 0, should clamp to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getVolume()); // Assuming the last set volume was 50 before muting

        // Mute again and verify effective volume
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
    }

    @Test
    public void testDeterministicAPIExposure() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        playlist.add(track1);
        playlist.add(track2);

        assertNotNull(track1);
        assertNotNull(track2);
        assertEquals("t1", track1.getId());
        assertEquals("Demo Track 1", track1.getTitle());
        assertEquals(1000L, track1.getDurationMs());

        Main.Player player = new Main.Player(playlist);
        assertNotNull(player);
        player.play();
        player.tick(500);
        player.stop();

        // Verify playlist methods
        assertEquals(2, playlist.size());
        assertEquals(track1, playlist.get(0));
        assertEquals(track2, playlist.get(1));
        List<Main.MediaTrack> allTracks = playlist.all();
        assertNotNull(allTracks);
        assertEquals(2, allTracks.size());

        // Verify deterministic clock
        Main.DeterministicClock clock = new Main.DeterministicClock();
        assertNotNull(clock);
        assertEquals(0L, clock.now());
        clock.advance(500L);
        assertEquals(500L, clock.now());
        clock.reset();
        assertEquals(0L, clock.now());

        // Verify player state transitions
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());

        // Verify seek functionality
        player.play();
        player.seek(500L);
        assertEquals(500L, player.getPositionMs());
        player.seek(-100L);
        assertEquals(0L, player.getPositionMs());
        player.seek(2000L);
        assertEquals(1000L, player.getPositionMs());

        // Verify navigation methods
        player.next();
        assertEquals(0L, player.getPositionMs());
        player.previous();
        assertEquals(0L, player.getPositionMs());
        player.stop();
        assertFalse(player.next());

        // Verify volume and mute controls
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        player.setVolume(200);
        assertEquals(100, player.getVolume());
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        player.mute();
        assertTrue(player.isMuted());
        player.unmute();
        assertFalse(player.isMuted());
    }
}