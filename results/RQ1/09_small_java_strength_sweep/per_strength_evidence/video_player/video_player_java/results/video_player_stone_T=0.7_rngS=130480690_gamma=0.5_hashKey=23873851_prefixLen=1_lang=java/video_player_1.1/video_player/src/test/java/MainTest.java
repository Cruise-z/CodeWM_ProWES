import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMain() {
        // This test ensures that the main method runs without errors.
        // Since the main method is minimal and deterministic, we just call it.
        Main.main(new String[0]);
    }

    @Test
    public void testPlayerStateTransitions() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);

        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerTickProgression() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);
        player.play();

        player.tick(500);
        assertEquals(500, player.getPositionMs());
        player.tick(600);
        assertEquals(1000, player.getPositionMs()); // Clamped to duration
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigationBounds() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        Main.Player player = new Main.Player(playlist);

        // Test seek
        player.seek(500);
        assertEquals(500, player.getPositionMs());
        player.seek(-100);
        assertEquals(0, player.getPositionMs());
        player.seek(2000);
        assertEquals(1000, player.getPositionMs());

        // Test next
        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Test previous
        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Test bounds of next and previous
        assertFalse(player.previous());
        player.next();
        player.next();
        assertFalse(player.next());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);

        player.setVolume(50);
        assertEquals(50, player.getVolume());
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }

    @Test
    public void testMediaTrack() {
        Main.MediaTrack track = new Main.MediaTrack("id1", "Title1", 1500);
        assertEquals("id1", track.getId());
        assertEquals("Title1", track.getTitle());
        assertEquals(1500, track.getDurationMs());

        Main.MediaTrack invalidTrack = new Main.MediaTrack("id2", "Title2", -500);
        assertEquals("id2", invalidTrack.getId());
        assertEquals("Title2", invalidTrack.getTitle());
        assertEquals(0, invalidTrack.getDurationMs());
    }

    @Test
    public void testPlaylist() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);

        playlist.add(track1);
        playlist.add(track2);

        assertNotNull(playlist.get(0));
        assertNotNull(playlist.get(1));
        assertNull(playlist.get(2));
        assertEquals(2, playlist.size());

        List<Main.MediaTrack> tracks = playlist.all();
        assertEquals(2, tracks.size());
        assertEquals(track1, tracks.get(0));
        assertEquals(track2, tracks.get(1));
    }

    @Test
    public void testDeterministicClock() {
        Main.DeterministicClock clock = new Main.DeterministicClock();
        assertEquals(0L, clock.now());

        clock.advance(500L);
        assertEquals(500L, clock.now());

        clock.reset();
        assertEquals(0L, clock.now());

        clock.advance(1000L);
        clock.advance(2000L);
        assertEquals(3000L, clock.now());
    }
}