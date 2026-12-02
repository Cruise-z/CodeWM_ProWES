import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testPlayerPlayPauseStop() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("1", "Demo Track 1", 2000));
        Main.Player player = new Main.Player(playlist);

        // Initial state check
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());

        // Play and tick
        player.play();
        player.tick(500);
        assertEquals(Main.Player.State.PLAYING, player.getState());
        assertEquals(500L, player.getPositionMs());

        // Pause and tick
        player.pause();
        player.tick(500);
        assertEquals(Main.Player.State.PAUSED, player.getState());
        assertEquals(500L, player.getPositionMs());

        // Stop and tick
        player.stop();
        player.tick(500);
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testPlayerSeekClamp() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("1", "Demo Track 1", 2000));
        Main.Player player = new Main.Player(playlist);
        player.play();

        // Seek forward within bounds
        player.seek(1000L);
        assertEquals(1000L, player.getPositionMs());

        // Seek past bounds should clamp to end
        player.seek(5000L);
        assertEquals(2000L, player.getPositionMs());

        // Seek backward within bounds
        player.seek(500L);
        assertEquals(500L, player.getPositionMs());

        // Negative seek should clamp to zero
        player.seek(-1000L);
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testPlayerNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("2", "Demo Track 2", 3000));
        Main.Player player = new Main.Player(playlist);
        player.play();

        // Initial track is first
        Main.MediaTrack track = player.getCurrentTrack();
        assertNotNull(track);
        assertEquals("Demo Track 1", track.getTitle());
        assertEquals(2000L, track.getDurationMs());

        // Go next track
        player.next();
        track = player.getCurrentTrack();
        assertNotNull(track);
        assertEquals("Demo Track 2", track.getTitle());
        assertEquals(3000L, track.getDurationMs());

        // Go previous track
        player.previous();
        track = player.getCurrentTrack();
        assertNotNull(track);
        assertEquals("Demo Track 1", track.getTitle());
        assertEquals(2000L, track.getDurationMs());

        // Try going previous when on first track
        player.previous();
        track = player.getCurrentTrack();
        assertNotNull(track);
        assertEquals(2000L, track.getDurationMs());
        assertEquals("Demo Track 1", track.getTitle());
    }

    @Test
    public void testPlayerVolumeAndMute() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("1", "Demo Track 1", 2000));
        Main.Player player = new Main.Player(playlist);
        player.play();

        // Initial volume and mute check
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Change volume
        player.setVolume(25);
        assertEquals(25, player.getVolume());

        // Mute and unmute
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(25, player.getEffectiveVolume());

        // Clamp to min
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Clamp to max
        player.setVolume(250);
        assertEquals(100, player.getVolume());
    }

    @Test
    public void testMainEntry() {
        // This is a weak check since Main.main() is deterministic and has no side effects.
        // In practice, you might call some API to ensure it doesn't crash or return unexpected results.
        Main.main(new String[0]);
    }
}