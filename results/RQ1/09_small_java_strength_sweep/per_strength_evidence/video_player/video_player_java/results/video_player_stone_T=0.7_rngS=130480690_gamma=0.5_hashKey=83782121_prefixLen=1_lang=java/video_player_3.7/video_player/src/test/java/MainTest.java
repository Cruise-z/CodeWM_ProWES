import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Player player;
    private Main.Playlist playlist;
    private Main.DeterministicClock clock;

    @BeforeEach
    public void setUp() {
        Main.MediaTrack track1 = new Main.MediaTrack("track1", "Song One", 5000);
        Main.MediaTrack track2 = new Main.MediaTrack("track2", "Song Two", 7000);

        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);

        player = new Main.Player(playlist);
        clock = new Main.DeterministicClock();
    }

    @Test
    public void testPlayPauseStopStateMachine() {
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());

        player.next();
        assertEquals(1, player.getCurrentIndex());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals("Song Two", player.getCurrentTrack().getTitle());

        player.stop();
        assertEquals(1, player.getCurrentIndex());

        player.previous();
        assertEquals(0, player.getCurrentIndex());

        player.stop();
        assertEquals(0, player.getCurrentIndex());

        assertFalse(player.previous()); // Should be false since we're already at the first track
    }

    @Test
    public void testTickDrivenProgression() {
        assertEquals(0, player.getPositionMs());

        player.play();
        assertEquals(0, player.getPositionMs());

        clock.advance(1000); // Simulate time passage
        player.tick(clock.now());
        assertEquals(1000, player.getPositionMs());

        clock.advance(2500); // Advance another 2.5 seconds
        player.tick(clock.now());
        assertEquals(3500, player.getPositionMs());

        clock.advance(2000); // Advance another 2 seconds, should end at duration
        player.tick(clock.now());
        assertEquals(5000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        assertFalse(player.next()); // No next track
        assertEquals(1, player.getCurrentIndex());

        assertFalse(player.next()); // Still no next track
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous()); // Should go back to track 1
        assertEquals(0, player.getCurrentIndex());

        assertEquals(5000, player.getDurationMs());
        assertEquals(0, player.getPositionMs());

        player.seek(6000); // Should be clamped at duration
        assertEquals(5000, player.getPositionMs());

        player.seek(2500); // Valid seek
        assertEquals(2500, player.getPositionMs());

        player.seek(-1000); // Should be clamped at 0
        assertEquals(0, player.getPositionMs());

        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        assertEquals(2500, player.getPositionMs());
        assertEquals(5000, player.getDurationMs());

        clock.advance(3000); // Advance past duration
        player.tick(clock.now());
        assertEquals(5000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertFalse(player.next()); // No next track
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous()); // Should go back to track 1
        assertEquals(0, player.getCurrentIndex());

        assertEquals(5000, player.getDurationMs());
        assertEquals(5000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        assertFalse(player.next()); // No next track
        assertEquals(1, player.getCurrentIndex());

        assertFalse(player.next()); // Still no next track
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous()); // Should go back to track 1
        assertEquals(0, player.getCurrentIndex());

        assertEquals(5000, player.getDurationMs());
        assertEquals(5000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        assertFalse(player.next()); // No next track
        assertEquals(1, player.getCurrentIndex());

        assertFalse(player.next()); // Still no next track
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous()); // Should go back to track 1
        assertEquals(0, player.getCurrentIndex());

        assertEquals(5000, player.getDurationMs());
        assertEquals(5000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClampBoundsAndNavigation() {
        assertEquals(0, player.getPositionMs());

        player.seek(6000); // Should be clamped at duration
        assertEquals(5000, player.getPositionMs());

        player.seek(2500); // Valid seek
        assertEquals(2500, player.getPositionMs());

        player.seek(-1000); // Should be clamped at 0
        assertEquals(0, player.getPositionMs());

        assertTrue(player.next()); // Navigate to next track
        assertEquals(1, player.getCurrentIndex());

        assertEquals(2500, player.getPositionMs()); // Position remains from last track
        assertEquals(7000, player.getDurationMs());

        assertTrue(player.previous()); // Navigate back to previous track
        assertEquals(0, player.getCurrentIndex());

        assertEquals(2500, player.getPositionMs()); // Position remains from last track
        assertEquals(5000, player.getDurationMs());

        assertFalse(player.previous()); // No previous track
        assertEquals(0, player.getCurrentIndex());

        assertFalse(player.next()); // Navigate to next track
        assertEquals(1, player.getCurrentIndex());

        assertFalse(player.next()); // No next track again
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous()); // Navigate back to previous track
        assertEquals(0, player.getCurrentIndex());

        assertEquals(2500, player.getPositionMs()); // Position remains from last track
        assertEquals(5000, player.getDurationMs());
    }

    @Test
    public void testVolumeClampBoundsAndMuteUnmute() {
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(110); // Clamp volume to max
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(50); // Normal volume
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(-10); // Clamp volume to min
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.unmute();
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(50); // Normal volume
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.mute();
        assertEquals(50, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.unmute();
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(110); // Clamp volume to max
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.mute();
        assertEquals(100, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.unmute();
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(0); // Volume at zero
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.mute();
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.unmute();
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertFalse(player.isMuted());
    }
}