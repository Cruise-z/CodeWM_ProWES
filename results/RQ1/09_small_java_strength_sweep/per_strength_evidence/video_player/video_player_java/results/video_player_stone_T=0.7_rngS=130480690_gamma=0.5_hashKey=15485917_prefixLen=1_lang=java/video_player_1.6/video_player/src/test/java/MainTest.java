import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainDemoWiring() {
        // This test checks that Main.main runs without errors and returns cleanly
        Main.main(new String[]{});
    }

    @Test
    public void testPlaybackStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);

        // Initial state should be STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play should transition to PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick should advance position
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Tick beyond duration should stop the player
        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);

        // Seek to a valid position
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek below 0 should clamp to 0
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        // Seek above duration should clamp to duration
        player.seek(1500);
        assertEquals(1000, player.getPositionMs());

        // Move to the next track
        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move to the previous track
        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Attempt to move previous when already at first track
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Attempt to move next when already at last track
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);

        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);

        // Volume starts at 100
        assertEquals(100, player.getVolume());

        // Set volume within bounds
        player.setVolume(50);
        assertEquals(50, player.getVolume());

        // Set volume below lower bound should clamp to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Set volume above upper bound should clamp to 100
        player.setVolume(150);
        assertEquals(100, player.getVolume());

        // Mute should set effective volume to 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute should restore original volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}