import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainDemo() {
        // This test ensures that Main.main runs without exceptions and completes successfully.
        Main.main(new String[]{});
    }

    @Test
    void testPlaybackStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 4000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 6000));
        Main.Player player = new Main.Player(playlist);

        // Initial state is STOPPED
        assertEquals(Main.Player.State.STOPPED, player.getState());

        // After play, state is PLAYING
        player.play();
        assertEquals(Main.Player.State.PLAYING, player.getState());

        // After pause, state is PAUSED
        player.pause();
        assertEquals(Main.Player.State.PAUSED, player.getState());

        // After stop, state is STOPPED and positionMs is reset to 0
        player.stop();
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    void testTickDrivenProgression() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 4000));
        Main.Player player = new Main.Player(playlist);

        // Position after playing and ticking
        player.play();
        player.tick(2000);
        assertEquals(2000L, player.getPositionMs());

        // Position after advancing past track duration
        player.tick(2500);
        assertEquals(4000L, player.getPositionMs());
        assertEquals(Main.Player.State.STOPPED, player.getState());

        // Position and state after advancing again (no change because stopped)
        player.tick(1000);
        assertEquals(4000L, player.getPositionMs());
        assertEquals(Main.Player.State.STOPPED, player.getState());
    }

    @Test
    void testSeekBoundsAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 4000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 6000));
        Main.Player player = new Main.Player(playlist);

        // Seek within the valid range and check the position
        player.play();
        player.seek(2000);
        assertEquals(2000L, player.getPositionMs());

        // Seek outside the valid range and check the clamp to 0 and Duration respectively
        player.seek(-1000);
        assertEquals(0L, player.getPositionMs());
        player.seek(6000);
        assertEquals(4000L, player.getPositionMs());

        // Navigate to the next track, check the state transition, and position reset
        player.next();
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(6000L, player.getDurationMs());

        // Navigate back to the previous track, check the state transition, and position reset
        player.previous();
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(4000L, player.getDurationMs());
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 4000));
        Main.Player player = new Main.Player(playlist);

        // Check the default volume is 50 and effective volume is calculated correctly
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        // Increase volume above max and ensure that the clamp to 100 occurs
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Decrease volume below min and ensure that the clamp to 0 occurs
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Check that the effective volume is properly set to 0 when muted
        player.setVolume(75);
        player.mute();
        assertEquals(75, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Check that the effective volume is properly set back to 75 on unmute
        player.unmute();
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());
    }
}