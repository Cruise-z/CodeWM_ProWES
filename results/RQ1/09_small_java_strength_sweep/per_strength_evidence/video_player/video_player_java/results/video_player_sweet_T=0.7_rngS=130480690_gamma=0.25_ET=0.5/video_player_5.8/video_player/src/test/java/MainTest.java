import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainDemo() {
        // Main.main does not return anything, so we focus on verifying side effects and internal state

        // Bootstrap demo player with one track, play, progress with ticks, and stop
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track = new Main.MediaTrack("t1", "Demo", 1000);
        playlist.add(track);

        Main.Player player = new Main.Player(playlist);

        // Verify initial state
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());

        // Play the track
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance another 600ms reaching EOF
        player.tick(600);
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Seek within the track range
        player.seek(200);
        assertEquals(200, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Seek outside the track range and get clamped to track duration
        player.seek(2000);
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate to the next track, which is null in this scenario
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate to the previous track, which is null in this scenario
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());

        // Verify pause behavior
        player.play();
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Verify stop behavior
        player.play();
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());

        // Verify volume behavior
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Verify mute/unmute behavior
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Verify effective volume is zero when muted
        player.setVolume(75);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
    }
}