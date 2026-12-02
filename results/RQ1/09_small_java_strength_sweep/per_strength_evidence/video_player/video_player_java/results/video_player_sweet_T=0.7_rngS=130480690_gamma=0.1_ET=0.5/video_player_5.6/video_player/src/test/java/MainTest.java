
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
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 4000));
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 6000));
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(2000);
        assertEquals(2000, player.getPositionMs());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.tick(2000);
        assertEquals(2000, player.getPositionMs()); // Position doesn't change because paused
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        player.play();
        assertEquals(0, player.getCurrentIndex());
        long seekPosition = player.seek(3000);
        assertEquals(3000, seekPosition);
        assertEquals(3000, player.getPositionMs());

        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        assertFalse(player.next()); // Cannot go next as the playlist is finished
        assertEquals(Main.State.STOPPED, player.getState());

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        assertFalse(player.previous()); // Cannot go previous as the playlist is at the start
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(60);
        assertEquals(60, player.getVolume());
        assertEquals(60, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(60, player.getEffectiveVolume());
    }

    @Test
    public void testTickDrivenProgression() {
        player.play();
        long position1 = player.tick(2000);
        assertEquals(2000, position1);
        long position2 = player.tick(2000);
        assertEquals(4000, position2);

        long position3 = player.tick(2000); // Would normally go beyond track, clamps to track duration
        assertEquals(4000, position3);

        long position4 = player.tick(6000); // Would normally go beyond track, clamps to track duration
        assertEquals(4000, position4);

        long position5 = player.tick(6000); // Would normally go beyond track, clamps to track duration
        assertEquals(4000, position5);
        assertEquals(Main.State.STOPPED, player.getState()); // Auto stopped at end of track
    }

    @Test
    public void testBoundaryConditions() {
        long seekBeforeBeginning = player.seek(-1000);
        assertEquals(0, seekBeforeBeginning);
        long seekAfterEnd = player.seek(6000);
        assertEquals(6000, seekAfterEnd);

        long seekOnBeginning = player.seek(0);
        assertEquals(0, seekOnBeginning);
        long seekOnEnd = player.seek(6000);
        assertEquals(6000, seekOnEnd);

        long seekInsideTrack = player.seek(3000);
        assertEquals(3000, seekInsideTrack);
    }
}