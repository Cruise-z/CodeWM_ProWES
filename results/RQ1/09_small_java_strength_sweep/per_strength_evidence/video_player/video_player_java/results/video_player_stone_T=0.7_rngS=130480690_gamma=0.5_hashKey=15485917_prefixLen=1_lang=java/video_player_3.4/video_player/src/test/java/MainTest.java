import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainDemoWiring() {
        Main.main(new String[]{});
        // This is a basic check to ensure the demo wiring in Main does not throw exceptions.
    }

    @Test
    public void testPlaybackStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 4000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(1500);
        assertEquals(1500, player.getPositionMs());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());

        player.play();
        player.tick(3000);
        assertEquals(Main.State.STOPPED, player.getState()); // Auto-stopped at end-of-track
        assertEquals(3000, player.getPositionMs()); // Position clamped to duration
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 4000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        
        player.seek(-1);
        assertEquals(0, player.getPositionMs()); // Clamps to 0

        player.seek(1500);
        assertEquals(1500, player.getPositionMs()); // Seeks correctly

        player.seek(3000000000L); // Very large seek value
        assertEquals(3000, player.getPositionMs()); // Clamps to duration
        assertEquals(Main.State.STOPPED, player.getState()); // Auto-stopped at end-of-track

        player.next();
        assertEquals(Main.State.STOPPED, player.getState()); // STOPS after next() if last track
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs()); // Position reset

        player.previous();
        assertEquals(Main.State.STOPPED, player.getState()); // STOPS after previous() if first track
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs()); // Position reset
    }

    @Test
    public void testVolumeControl() {
        Main.Player player = new Main.Player(new Main.Playlist());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(150); // Clamps to 100
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(1000000000); // Very large volume
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(0);
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(-1);
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(1500000000); // Very negative volume
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(75);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }
}