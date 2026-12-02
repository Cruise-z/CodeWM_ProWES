import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testPlayerStateMachine() {
        // Create playlist
        Main.Playlist playlist = new Main.Playlist();

        // Create media tracks
        Main.MediaTrack track1 = new Main.MediaTrack("1", "Demo Track 1", 3000);
        Main.MediaTrack track2 = new Main.MediaTrack("2", "Demo Track 2", 4000);

        // Add media tracks to playlist
        playlist.add(track1);
        playlist.add(track2);

        // Create player with playlist
        Main.Player player = new Main.Player(playlist);

        // Initial state checks
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(3000, player.getDurationMs());
        assertNotNull(player.getCurrentTrack());

        // Play and tick
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(1000);
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(1000, player.getPositionMs());

        // Pause and resume
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(1000, player.getPositionMs());

        // Seek to middle of track
        player.seek(1500);
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(1500, player.getPositionMs());

        // Play and reach end of track
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(1600); // This should move us to the end and pause automatically
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(3000, player.getPositionMs());

        // Next track and verify state
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(4000, player.getDurationMs());
        assertNotNull(player.getCurrentTrack());

        // Previous track and verify state
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(3000, player.getDurationMs());
        assertNotNull(player.getCurrentTrack());

        // Try to go previous again (shouldn't change)
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(3000, player.getDurationMs());
        assertNotNull(player.getCurrentTrack());

        // Try to go next past last track (shouldn't change)
        assertTrue(player.next());
        assertTrue(player.next());
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(4000, player.getDurationMs());
        assertNotNull(player.getCurrentTrack());
    }

    @Test
    void testSeekAndNavBoundaryClamping() {
        // Create playlist
        Main.Playlist playlist = new Main.Playlist();

        // Create media tracks
        Main.MediaTrack track1 = new Main.MediaTrack("1", "Demo Track 1", 3000);

        // Add media tracks to playlist
        playlist.add(track1);

        // Create player with playlist
        Main.Player player = new Main.Player(playlist);

        // Play and try seek beyond bounds
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.seek(1000000000); // Beyond duration
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(3000, player.getPositionMs());

        // Play and try seek below bounds
        player.seek(-5); // Negative
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(0, player.getPositionMs());

        // Try next on last track
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getCurrentTrack().getDurationMs());

        // Try previous on first track
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getCurrentTrack().getDurationMs());
    }

    @Test
    void testVolumeControlRules() {
        // Create playlist
        Main.Playlist playlist = new Main.Playlist();

        // Create media tracks
        Main.MediaTrack track1 = new Main.MediaTrack("1", "Demo Track 1", 3000);

        // Add media tracks to playlist
        playlist.add(track1);

        // Create player with playlist
        Main.Player player = new Main.Player(playlist);

        // Check default volume
        assertEquals(100, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(100, player.getEffectiveVolume()); // Should be same as volume when not muted

        // Mute and verify volume
        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // Should be zero when muted, regardless of volume setting

        // Unmute and verify volume
        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(100, player.getEffectiveVolume()); // Should be same as volume when unmuted

        // Increase volume beyond max and verify volume
        player.setVolume(120);
        assertEquals(100, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(100, player.getEffectiveVolume()); // Should be clamped at max when unmuted

        // Decrease volume below min and verify volume
        player.setVolume(-5);
        assertEquals(0, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // Should be clamped at min even if unmuted
    }
}