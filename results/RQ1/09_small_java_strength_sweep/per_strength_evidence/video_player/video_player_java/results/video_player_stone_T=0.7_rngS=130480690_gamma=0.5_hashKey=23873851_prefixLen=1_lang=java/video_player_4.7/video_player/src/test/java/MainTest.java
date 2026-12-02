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

        // Seek negative value should clamp to zero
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

        // Start on first track
        Main.MediaTrack currentTrack = player.getCurrentTrack();
        assertNotNull(currentTrack);
        assertEquals(2000L, currentTrack.getDurationMs());

        // Advance to next track
        boolean navigatedToNext = player.next();
        assertTrue(navigatedToNext);
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        currentTrack = player.getCurrentTrack();
        assertNotNull(currentTrack);
        assertEquals(3000L, currentTrack.getDurationMs());

        // Go back to previous track
        boolean navigatedToPrevious = player.previous();
        assertTrue(navigatedToPrevious);
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        currentTrack = player.getCurrentTrack();
        assertNotNull(currentTrack);
        assertEquals(2000L, currentTrack.getDurationMs());

        // Try to go previous when on first track
        navigatedToPrevious = player.previous();
        assertFalse(navigatedToPrevious);
        assertEquals(Main.Player.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerVolumeMute() {
        Main.Playlist playlist = new Main.Playlist();
        Main.Player player = new Main.Player(playlist);
        player.setVolume(50);

        // Initial volume and mute check
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Mute and check
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Change volume while muted and ensure effective volume stays zero
        player.setVolume(25);
        assertEquals(25, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute and ensure effective volume reflects volume set
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(25, player.getEffectiveVolume());

        // Clamp too-high and too-low volumes
        player.setVolume(200);
        assertEquals(100, player.getVolume());

        player.setVolume(-50);
        assertEquals(0, player.getVolume());

    }
}