import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainBootstrap() {
        // This test checks that the main method runs without errors.
        Main.main(new String[]{});
    }

    @Test
    public void testPlayerStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Demo Track 1", 2000));
        Main.Player player = new Main.Player(playlist);

        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play should transition to PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick should progress time
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Tick beyond duration should stop playback
        player.tick(2000);
        assertEquals(2000, player.getDurationMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Pause should do nothing when already STOPPED
        player.pause();
        assertEquals(Main.State.STOPPED, player.getState());

        // Play should restart from last position
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
    }

    @Test
    public void testSeekClampAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Demo Track 1", 2000));
        Main.Player player = new Main.Player(playlist);

        // Seek should clamp to [0, duration]
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        player.seek(2500);
        assertEquals(2000, player.getDurationMs());
        assertEquals(2000, player.getPositionMs());

        // Seek should allow within bounds
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Previous should not move if already on first track
        assertFalse(player.previous());
        assertEquals(500, player.getPositionMs());

        // Add second track
        playlist.add(new Main.MediaTrack("track2", "Demo Track 2", 3000));

        // Next should move to next track
        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertNotNull(player.getCurrentTrack());
        assertEquals("track2", player.getCurrentTrack().getId());

        // Previous should move back
        assertTrue(player.previous());
        assertNotNull(player.getCurrentTrack());
        assertEquals("track1", player.getCurrentTrack().getId());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.Player player = new Main.Player(playlist);

        // Initial volume should be 50
        assertEquals(50, player.getVolume());

        // Volume should clamp to [0, 100]
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Mute should set effective volume to 0
        player.setVolume(50);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute should restore original volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Muted should report effective volume as 0
        player.setVolume(50);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        // Reset to default
        player.setVolume(50);
        player.unmute();
        assertEquals(50, player.getEffectiveVolume());
    }
}