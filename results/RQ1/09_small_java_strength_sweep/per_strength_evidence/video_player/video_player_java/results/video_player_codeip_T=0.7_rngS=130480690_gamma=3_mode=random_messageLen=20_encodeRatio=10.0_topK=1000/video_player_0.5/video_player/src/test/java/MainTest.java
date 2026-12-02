import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));
        Main.Player player = new Main.Player(playlist);

        // Initial state should be STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play should transition to PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick should advance position
        player.tick(1500);
        assertEquals(1500, player.getPositionMs());

        // Tick beyond duration should stop and clamp position
        player.tick(2000);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(3000, player.getPositionMs());

        // Stop should reset position
        player.play();
        player.tick(1000);
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));
        Main.Player player = new Main.Player(playlist);

        // Seek should clamp to [0, duration]
        player.seek(-1000);
        assertEquals(0, player.getPositionMs());
        player.seek(5000);
        assertEquals(3000, player.getPositionMs());
        player.seek(1500);
        assertEquals(1500, player.getPositionMs());

        // Next should move to next track and reset position
        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Previous should move to previous track and reset position
        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Attempting to navigate out of bounds should fail
        assertFalse(player.previous());
        assertFalse(player.next());
        player.next(); // Move to second track
        assertFalse(player.next()); // Attempt to go past last track
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        Main.Player player = new Main.Player(playlist);

        // Volume should be clamped to [0, 100]
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        player.setVolume(50);
        assertEquals(50, player.getVolume());

        // Mute should set effective volume to 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute should restore original volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntryPoint() {
        // This test checks that Main.main runs deterministically without side effects
        Main.main(new String[]{});
        // Since Main.main does not return anything or modify global state, we can't assert much here.
        // The absence of exceptions or side effects is the primary concern.
    }
}