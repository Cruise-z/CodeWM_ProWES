import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {
    private Main.Playlist playlist;
    private Main.MediaTrack track1;
    private Main.MediaTrack track2;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000L);
        track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000L);

        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);

        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        assertEquals(Main.State.STOPPED, player.getState());
        
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        
        player.tick(500L);
        assertEquals(500L, player.getPositionMs());
        
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        
        player.tick(500L); // Position should not change
        assertEquals(500L, player.getPositionMs());
        
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testSeekNavigationBounds() {
        player.play();
        
        player.seek(500L);
        assertEquals(500L, player.getPositionMs());
        
        assertThrows(IllegalArgumentException.class, () -> player.seek(-1L));
        assertThrows(IllegalArgumentException.class, () -> player.seek(1100L));

        player.stop();

        player.next();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());

        player.previous();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        
        player.stop();

        player.previous(); // Should remain at the first track
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeMuteUnmute() {
        assertEquals(50, player.getVolume()); // Default volume
        
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        assertThrows(IllegalArgumentException.class, () -> player.setVolume(-1));
        assertThrows(IllegalArgumentException.class, () -> player.setVolume(101));

        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(0);
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(0, player.getEffectiveVolume()); // Effective volume still 0 because setVolume was already 0
    }

    @Test
    public void testTickDrivenProgression() {
        player.play();
        
        player.tick(500L);
        assertEquals(500L, player.getPositionMs());
        
        player.tick(600L); // Total tick 1100L, exceeding track1 duration, should move to track2
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(1L, player.getCurrentIndex());
        assertEquals(100L, player.getPositionMs()); // 1100L - 1000L (duration of track1)
        
        player.tick(2000L); // Exceed track2 duration, player should be stopped
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testMainDemoWiring() {
        Main.main(new String[0]); // This should run clean without errors
        assertEquals(Main.State.STOPPED, player.getState());
    }
}