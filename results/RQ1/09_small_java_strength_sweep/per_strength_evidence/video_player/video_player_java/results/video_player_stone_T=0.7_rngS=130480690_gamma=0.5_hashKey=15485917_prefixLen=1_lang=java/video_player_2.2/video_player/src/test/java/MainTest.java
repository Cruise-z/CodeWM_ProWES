import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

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
        player.tick(2000);  // Two seconds into track 2
        assertEquals(2000, player.getPositionMs());
        assertEquals(track2, player.getCurrentTrack());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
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

        player.seek(1000);  // Seek to 1 second
        assertEquals(1000, player.getPositionMs());

        player.seek(-1000);  // Seek to invalid negative time
        assertEquals(0, player.getPositionMs());

        player.seek(10000);  // Seek to past end of track
        assertEquals(3000, player.getPositionMs());

        player.next();  // Move to next track
        assertTrue(player.getCurrentTrack() == track2);
        assertEquals(0, player.getPositionMs());  // Position reset

        player.previous();  // Move to previous track
        assertTrue(player.getCurrentTrack() == track1);
        assertEquals(0, player.getPositionMs());  // Position reset

        assertFalse(player.previous());  // No previous track
        assertTrue(player.getCurrentTrack() == track1);
        assertEquals(0, player.getPositionMs());  // Position reset

        assertFalse(player.next());  // No next track
        assertTrue(player.getCurrentTrack() == track1);
        assertEquals(0, player.getPositionMs());  // Position reset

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
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(150);  // Volume too high
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10);  // Volume too low
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntry() {
        Main.main(new String[0]);
        // This test case checks that the Main entry point runs without errors and returns cleanly.
        // Since there are no assertions or side effects, the presence of no exceptions implies success.
    }
}