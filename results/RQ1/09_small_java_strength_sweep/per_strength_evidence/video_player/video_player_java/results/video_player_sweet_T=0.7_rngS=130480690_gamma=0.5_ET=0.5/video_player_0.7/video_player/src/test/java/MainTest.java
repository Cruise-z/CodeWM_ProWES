import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testPlayerBasicFunctionality() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));

        Main.Player player = new Main.Player(playlist);

        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(500);
        assertEquals(500, player.getPositionMs());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.tick(500);
        assertEquals(500, player.getPositionMs()); // Position should not change when paused

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs()); // Position should reset when stopped
    }

    @Test
    public void testPlayerSeekFunctionality() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));

        Main.Player player = new Main.Player(playlist);

        player.seek(200);
        assertEquals(200, player.getPositionMs());

        player.seek(2000); // Beyond track duration
        assertEquals(1000, player.getPositionMs()); // Should clamp to track duration

        player.seek(-100); // Below zero
        assertEquals(0, player.getPositionMs()); // Should clamp to zero
    }

    @Test
    public void testPlayerNavigationFunctionality() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));

        Main.Player player = new Main.Player(playlist);

        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());

        assertFalse(player.next()); // Already at the last track

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());

        assertFalse(player.previous()); // Already at the first track
    }

    @Test
    public void testPlayerVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        Main.Player player = new Main.Player(playlist);

        assertEquals(50, player.getVolume()); // Default volume is 50%

        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.setVolume(110); // Above max volume
        assertEquals(100, player.getVolume());

        player.setVolume(-10); // Below min volume
        assertEquals(0, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume()); // Volume was set to 0 when muted
    }
}