
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 42000)); // 42 seconds
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 60000)); // 60 seconds
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testTickDrivenProgression() {
        player.play();
        player.tick(5000); // 5 seconds
        assertEquals(5000, player.getPositionMs());

        player.tick(60000); // 60 seconds
        assertEquals(42000, player.getPositionMs()); // Bound to track duration

        player.tick(60000); // 60 seconds
        assertEquals(Main.State.STOPPED, player.getState()); // Should stop at the end of the track
    }

    @Test
    public void testSeekFunctionality() {
        player.play();
        long newPosition = player.seek(60000); // 1 minute
        assertEquals(42000, newPosition); // Bound to track duration

        newPosition = player.seek(20000); // 20 seconds
        assertEquals(20000, newPosition);

        newPosition = player.seek(-1000); // Negative should go to 0
        assertEquals(0, newPosition);

        newPosition = player.seek(60000); // 1 minute
        assertEquals(42000, newPosition); // Bound to track duration
    }

    @Test
    public void testNextPreviousNavigation() {
        player.play();
        assertTrue(player.next());

        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(60000, player.getDurationMs());
        assertEquals(60000, player.all().get player.getCurrentIndex()).getDurationMs());

        assertFalse(player.next());

        assertTrue(player.previous());

        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(42000, player.getDurationMs());
        assertEquals(42000, player.all().get(player.getCurrentIndex()).getDurationMs());

        assertFalse(player.previous());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(80);
        assertEquals(80, player.getVolume());

        player.setVolume(150); // Outside valid range
        assertEquals(100, player.getVolume());

        player.setVolume(-10); // Outside valid range
        assertEquals(0, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume()); // still effective volume 0 while setVolume has yet called again

        player.setVolume(60);
        assertEquals(60, player.getEffectiveVolume());

        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(60, player.getEffectiveVolume());
    }

    @Test
    public void testFullAPIUsage() {
        player.play();
        player.tick(5000); // 5 seconds
        long newPosition = player.seek(60000); // 1 minute
        assertEquals(42000, newPosition); // Bound to track duration

        player.pause();
        long positionInPause = player.tick(60000);
        assertEquals(42000, positionInPause);
        assertEquals(Main.State.PAUSED, player.getState());

        player.stop();
        long positionAfterStop = player.tick(60000);
        assertEquals(0, positionAfterStop);
        assertEquals(Main.State.STOPPED, player.getState());

        assertTrue(player.next());
        long positionInTrack2 = player.tick(60000);
        assertEquals(60000, positionInTrack2);

        assertTrue(player.previous());
        long positionInTrack1Again = player.tick(60000);
        assertEquals(42000, positionInTrack1Again);

        player.setVolume(60);
        long positionInTrack1WithNonZeroVolume = player.tick(60000);
        assertEquals(42000, positionInTrack1WithNonZeroVolume);
        assertEquals(60, player.getEffectiveVolume());

        player.mute();
        long positionInTrack1WithZeroVolume = player.tick(60000);
        assertEquals(42000, positionInTrack1WithZeroVolume);
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        long positionInTrack1WithUnmutedVolume = player.tick(60000);
        assertEquals(42000, positionInTrack1WithUnmutedVolume);
        assertEquals(60, player.getEffectiveVolume());
    }
}