
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testPlayerBasicPlayback() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1500));
        Main.Player player = new Main.Player(playlist);

        // Initial state check
        assertEquals(Main.State.STOPPED, player.getState());

        // Play track
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Progression
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        
        // Pause track
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // No progression when paused
        player.tick(200);
        assertEquals(500, player.getPositionMs());
        
        // Resume playing
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Progression after resume
        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState());

        // Position reaches track end
        assertEquals(1500, player.getPositionMs());
        
        // Automatic stop at the end
        assertFalse(player.next());

        // Position reset after automatic stop
        assertEquals(0, player.getPositionMs());
        
        // Current track index changed
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    void testPlayerNextPreviousNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1500));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        Main.Player player = new Main.Player(playlist);

        // Navigate to next track
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        
        // Position reset after navigation to next track
        assertEquals(0, player.getPositionMs());
        
        // Current track index changed to 1
        assertEquals(1, player.getCurrentIndex());

        // Navigate back to previous track
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());

        // Position reset after navigation to previous track
        assertEquals(0, player.getPositionMs());
        
        // Current track index changed to 0
        assertEquals(0, player.getCurrentIndex());
        
        // Cannot navigate beyond the start
        assertFalse(player.previous());

        // Cannot navigate beyond the end
        assertFalse(player.next());
        assertFalse(player.next());

        // Position remains unchanged
        assertEquals(0, player.getPositionMs());
        
        // Current track index remains last valid track
        assertEquals(2, player.getCurrentIndex());
    }

    @Test
    void testPlayerSeekBounds() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1500));
        Main.Player player = new Main.Player(playlist);

        // Seek within bounds
        player.seek(750);
        assertEquals(750, player.getPositionMs());
        
        // Seek to start
        player.seek(0);
        assertEquals(0, player.getPositionMs());
        
        // Seek to end
        player.seek(1500);
        assertEquals(1500, player.getPositionMs());
        
        // Seek below bounds clamps to start
        player.seek(-100);
        assertEquals(0, player.getPositionMs());
        
        // Seek above bounds clamps to end
        player.seek(2000);
        assertEquals(1500, player.getPositionMs());
    }

    @Test
    void testPlayerVolumeAndMuteControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1500));
        Main.Player player = new Main.Player(playlist);

        // Initial volume is default max (100)
        assertEquals(100, player.getVolume());
        
        // Check effective volume is default volume
        assertEquals(100, player.getEffectiveVolume());

        // Volume clamp to bounds: setVolume below bounds
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        
        // Check effective volume is minimum when muted
        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        // Check volume is unmuted
        assertFalse(player.isMuted());

        // Check effective volume is default volume when unmuted
        player.unmute();
        assertEquals(100, player.getEffectiveVolume());
        
        // Volume clamp to bounds: setVolume above bounds
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Check effective volume is default volume when unmuted
        assertEquals(100, player.getEffectiveVolume());
        
        // Check volume is unmuted
        assertFalse(player.isMuted());

        // Check effective volume is minimum when muted
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        
        // Check volume is muted
        assertTrue(player.isMuted());
    }
}