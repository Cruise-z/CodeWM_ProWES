// src/test/java/MainTest.java
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Player player;
    private MediaTrack track1;
    private MediaTrack track2;
    private Playlist playlist;

    @BeforeEach
    public void setUp() {
        track1 = new Main.MediaTrack("t1", "First Track", 1000L);
        track2 = new Main.MediaTrack("t2", "Second Track", 2000L);

        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);

        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayAndPauseTickStateMachine() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(500L);
        assertEquals(500L, player.getPositionMs());

        player.tick(501L); // This should move player into paused/STOPPED state
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testNextTrack() {
        player.play();
        player.tick(1100L); // Move to the end
        assertEquals(Main.State.STOPPED, player.getState());

        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPreviousTrack() {
        player.current(1); // Move to second track
        player.previous();
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testSeekClamping() {
        player.setVolume(75);

        player.seek(-1L);       // Seeking beyond left boundary
        assertEquals(0L, player.getPositionMs());

        player.tick(1101L);     // Moving to the end
        assertEquals(Main.State.STOPPED, player.getState());

        player.previous();        // Going back to first track
        player.tick(11L);         // Advancing a little
        assertEquals(11L, player.getPositionMs());

        player.seek(1111L);     // Seeking beyond right boundary
        assertEquals(1000L, player.getPositionMs());
    }

    @Test
    public void testSetVolume() {
        player.setVolume(-1);       // Out of lower bound
        assertEquals(0, player.getVolume());

        player.setVolume(111);      // Out of upper bound
        assertEquals(100, player.getVolume());

        player.setVolume(55);       // Within valid range
        assertEquals(55, player.getVolume());

        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(75);       // Change volume while muted
        assertEquals(75, player.getVolume());   // Actual value unchanged
        assertEquals(0, player.getEffectiveVolume());  // Effective volume still silent
        player.unmute();             // Restore volume
        assertEquals(75, player.getEffectiveVolume());  // Effective volume restored
    }

    @Test
    public void testInitialConditionsAndBoundaryStates() {
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(50, player.getVolume());  // Initial default volume
        assertFalse(player.isMuted());

        player.tick(1L);         // Ticking in initial state has no effect
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testMainMethodWiresComponentsCorrectly() {
        assertDoesNotThrow(() -> Main.main(new String[]{}));
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testGetCurrentTrack() {
        assertEquals(track1, player.getCurrentTrack());
    }

    @Test
    public void testGetCurrentTrackThrowsOnInvalidTrackIndex() {
        player.current(-1);
        assertThrows(IllegalStateException.class, player::getCurrentTrack);

        player.current(2);
        assertThrows(IllegalStateException.class, player::getCurrentTrack);
    }

    @Test
    public void testNegativeDurationThrowsOnMediaTrackCreation() {
        assertThrows(IllegalArgumentException.class, () -> new Main.MediaTrack("invalid", "Negative Duration Track", -5L));
    }

    @Test
    public void testNextTrackBounds() {
        assertFalse(player.next());
        player.current(1);
        assertFalse(player.next());
    }

    @Test
    public void testPreviousTrackBounds() {
        assertFalse(player.previous());
    }

    @Test
    public void testStopResetsPosition() {
        player.tick(1L);         // Ticked for 1 ms
        assertEquals(1L, player.getPositionMs());

        player.stop();             // Expected position is reset to 0
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testPauseLeavesAtCurrentTimePosition() {
        player.tick(5L);         // Ticked for 5ms
        assertEquals(5L, player.getPositionMs());

        player.pause();             // Expected position stays at 0
        assertEquals(5L, player.getPositionMs());
    }

    @Test
    public void testStopAfterSeekToEnd() {
        player.tick(1111L);     // Seeking beyond right boundary
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testStopAfterSeekWithinTrack() {
        player.tick(555L);     // Seeking within the track
        player.stop();             // Expected position is reset to 0
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testGetCurrentIndexReturnsCorrectValue() {
        player.current(1);
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testGetCurrentIndexThrowsOnInvalidTrackIndexAfterModification() {
        player.current(-1);
        assertThrows(IllegalArgumentException.class, player::getCurrentIndex);

        player.current(2);
        assertThrows(IllegalArgumentException.class, player::getCurrentIndex);
    }

    private void assertDoesNotThrow(Runnable runnable) {
        try {
            runnable.run();
        } catch (Exception e) {
            throw new AssertionError("Expected to run successfully, instead got: ", e);
        }
    }
}