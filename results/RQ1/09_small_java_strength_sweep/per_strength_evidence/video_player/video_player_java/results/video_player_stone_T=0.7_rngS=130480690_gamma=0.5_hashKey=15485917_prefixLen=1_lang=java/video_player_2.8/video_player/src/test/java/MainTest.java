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
        assertEquals(1000, player.getPositionMs());  // Position should stay the same after stop
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 4000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        player.seek(-1000);  // Seek before track start
        assertEquals(0, player.getPositionMs());

        player.seek(4000);  // Seek beyond track end
        assertEquals(3000, player.getPositionMs());  // Clamps to duration of the first track

        assertFalse(player.previous());  // No previous track
        assertEquals(0, player.currentIndex);

        player.next();
        assertEquals(1, player.currentIndex);
        assertEquals(0, player.getPositionMs());  // Position reset on next track

        player.next();
        assertFalse(player.next());  // No next track
        assertEquals(1, player.currentIndex);
    }

    @Test
    public void testVolumeAndMute() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);

        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);

        player.setVolume(150);  // Volume too high
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-100);  // Volume too low
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(75);  // Normal volume
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.mute();  // Mute player
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();  // Unmute player
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntry() {
        Main.main(new String[]{});
        // This is a basic test to ensure the entry point runs without errors
        // Since there are no assertions here, we assume the method completes successfully
        // Additional assertions could be added if necessary
    }
}