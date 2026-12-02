import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayAndTick() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 4000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(1500);  // Halfway through track 1
        assertEquals(1500, player.getPositionMs());
        assertEquals(track1, player.getCurrentTrack());

        player.tick(1500);  // End of track 1
        assertEquals(3000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        player.next();
        player.tick(1000);  // First 1 second of track 2
        assertEquals(1000, player.getPositionMs());
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(Main.State.PLAYING, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs());  // Position should not reset on stop
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 4000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        player.play();

        player.seek(1500);
        assertEquals(1500, player.getPositionMs());

        player.seek(-100);  // Seek before track start
        assertEquals(0, player.getPositionMs());

        player.seek(4000);  // Seek after track end
        assertEquals(3000, player.getPositionMs());

        assertTrue(player.next());  // Move to next track
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        assertFalse(player.next());  // No next track
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        assertTrue(player.previous());  // Move to previous track
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        assertFalse(player.previous());  // No previous track
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);

        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(150);  // Volume above max
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10);  // Volume below min
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntry() {
        Main.main(new String[0]);
        // This is a basic check to ensure the entry point runs without errors.
        // Detailed behavior testing covered in other tests.
    }
}