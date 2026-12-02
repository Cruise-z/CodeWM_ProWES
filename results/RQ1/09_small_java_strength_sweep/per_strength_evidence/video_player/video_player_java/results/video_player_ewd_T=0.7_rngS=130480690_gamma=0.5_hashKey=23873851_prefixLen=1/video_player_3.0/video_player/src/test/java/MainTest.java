import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainBootstrap() {
        // This test ensures that the main method runs without errors.
        Main.main(new String[]{});
    }

    @Test
    public void testPlayerStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo", 1000));
        Main.Player player = new Main.Player(playlist);

        // Initial state
        assertEquals(Main.Player.State.STOPPED, player.getState());

        // Play and tick
        player.play();
        assertEquals(Main.Player.State.PLAYING, player.getState());
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Tick beyond duration and stop automatically
        player.tick(501);
        assertEquals(Main.Player.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo", 1000));
        Main.Player player = new Main.Player(playlist);

        // Add second track
        playlist.add(new Main.MediaTrack("t2", "Demo 2", 2000));

        // Initial state
        player.play();

        // Seek clamping
        player.seek(-100);
        assertEquals(0, player.getPositionMs());
        player.seek(2000);
        assertEquals(1000, player.getPositionMs());

        // Next and previous
        assertTrue(player.next());
        assertEquals(2, playlist.get(player.getCurrentIndex()).getDurationMs());
        player.play(); // Start playing the next track

        player.previous();
        assertEquals(1, playlist.get(player.getCurrentIndex()).getDurationMs());
        player.play(); // Start playing the previous track

        // Attempt to go previous when already at start
        assertFalse(player.previous());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.Player player = new Main.Player(playlist);
        player.setVolume(50);

        // Check default volume
        assertEquals(50, player.getVolume());

        // Set volume within bounds
        player.setVolume(100);
        assertEquals(100, player.getVolume());

        // Set volume clamping
        player.setVolume(101);
        assertEquals(100, player.getVolume());

        player.setVolume(-1);
        assertEquals(0, player.getVolume());

        // Mute and unmute
        player.unmute();
        player.setVolume(50);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(50, player.getEffectiveVolume());
    }

    @Test
    public void testDeterministicClock() {
        Main.DeterministicClock clock = new Main.DeterministicClock();

        // Initial state
        assertEquals(0L, clock.now());

        // Advance time
        clock.advance(500);
        assertEquals(500L, clock.now());

        // Reset clock
        clock.reset();
        assertEquals(0L, clock.now());

        // Advance after reset
        clock.advance(250);
        assertEquals(250L, clock.now());
    }

    @Test
    public void testMediaTrackAndPlaylist() {
        Main.Playlist playlist = new Main.Playlist();
        assertNotNull(playlist);
        assertEquals(0, playlist.size());

        Main.MediaTrack track1 = new Main.MediaTrack("track1", "First Track", 3000);
        assertNotNull(track1);
        assertEquals("track1", track1.getId());
        assertEquals("First Track", track1.getTitle());
        assertEquals(3000L, track1.getDurationMs());

        Main.MediaTrack track2 = new Main.MediaTrack("track2", "Second Track", 4000);
        assertNotNull(track2);
        assertEquals("track2", track2.getId());
        assertEquals("Second Track", track2.getTitle());
        assertEquals(4000L, track2.getDurationMs());

        // Add tracks to playlist
        playlist.add(track1);
        playlist.add(track2);
        assertEquals(2, playlist.size());

        // Get tracks by index
        Main.MediaTrack retrievedTrack1 = playlist.get(0);
        assertNotNull(retrievedTrack1);
        assertEquals(track1, retrievedTrack1);

        Main.MediaTrack retrievedTrack2 = playlist.get(1);
        assertNotNull(retrievedTrack2);
        assertEquals(track2, retrievedTrack2);

        // Check all tracks
        List<Main.MediaTrack> tracks = playlist.all();
        assertNotNull(tracks);
        assertEquals(2, tracks.size());
        assertEquals(track1, tracks.get(0));
        assertEquals(track2, tracks.get(1));

        // Check out-of-bounds exception
        Exception e = null;
        try {
            playlist.get(2);
        } catch (IndexOutOfBoundsException ex) {
            e = ex;
        }
        assertNotNull(e);

        // Check playlist limit (if applicable)
        // Assuming a limit of 100 tracks by default
        for (int i = 0; i < 98; i++) {
            playlist.add(new Main.MediaTrack("track" + (i + 3), "Track " + (i + 3), 5000));
        }
        assertEquals(100, playlist.size());

        // Check adding to a full playlist
        Exception e2 = null;
        try {
            playlist.add(new Main.MediaTrack("track101", "Track 101", 6000));
        } catch (RuntimeException ex) {
            e2 = ex;
        }
        assertNotNull(e2);
    }
}