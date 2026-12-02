import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testPlayerStateTransitions() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("1", "Track 1", 10000);
        Main.MediaTrack track2 = new Main.MediaTrack("2", "Track 2", 12000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);

        // Initially STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Transition to PLAYING on play()
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Transition to PAUSED on pause()
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Transition to STOPPED on stop()
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testPlayerPositionProgression() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("1", "Track 1", 10000);

        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);

        // Play track and tick 5000ms
        player.play();
        player.tick(5000);
        assertEquals(5000, player.getPositionMs());

        // Tick another 5000ms to stop at durationMs (clamp)
        player.tick(6000); // Should clamp to 10000ms and stop
        assertEquals(10000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testPlayerSeekAndNavigationBounds() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("1", "Track 1", 10000);
        Main.MediaTrack track2 = new Main.MediaTrack("2", "Track 2", 12000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);

        // Seek within bounds of track 1
        player.seek(5000);
        assertEquals(5000, player.getPositionMs());

        // Seek past bounds of track 1, should stop at durationMs and set index to -1
        player.seek(11000); // Past duration of track 1, should stop at durationMs and set index to -1
        assertEquals(10000, player.getPositionMs());
        assertEquals(-1, player.getCurrentIndex());

        // Reset to valid state
        player.play();
        assertEquals(0, player.getPositionMs());

        // Next song, should change track and reset position
        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(12000, player.getDurationMs());

        // Previous song, should change track and reset position
        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(10000, player.getDurationMs());

        // Next song, then next song again (out of bounds), should stop at durationMs and set index to -1
        assertTrue(player.next());
        assertFalse(player.next());
        assertEquals(-1, player.getCurrentIndex());

        // Previous song, then previous song again (out of bounds), should stop at durationMs and set index to -1
        assertTrue(player.previous());
        assertFalse(player.previous());
        assertEquals(-1, player.getCurrentIndex());
    }

    @Test
    void testPlayerVolumeAndMuteControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("1", "Track 1", 10000);

        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);

        // Volume control within bounds
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        // Volume control clamping to lower bound
        player.setVolume(-100);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Volume control clamping to upper bound
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Mute control, should make effective volume 0
        player.mute();
        assertEquals(100, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        // Unmute, should revert to previous non-zero volume
        player.unmute();
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
        assertFalse(player.isMuted());
    }
}