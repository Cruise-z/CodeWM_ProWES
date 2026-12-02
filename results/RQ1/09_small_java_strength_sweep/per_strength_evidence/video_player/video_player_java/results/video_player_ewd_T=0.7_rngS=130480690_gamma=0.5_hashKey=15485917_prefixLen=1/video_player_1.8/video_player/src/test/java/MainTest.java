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

        player.next();  // Move to track 2
        player.play();
        player.tick(1000);  // First second of track 2
        assertEquals(1000, player.getPositionMs());
        assertEquals(track2, player.getCurrentTrack());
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

        player.seek(2000);  // Seek to the middle of track 1
        assertEquals(2000, player.getPositionMs());

        player.seek(-1000);  // Seek before start of track 1, should clamp to 0
        assertEquals(0, player.getPositionMs());

        player.seek(4000);  // Seek past end of track 1, should clamp to duration
        assertEquals(3000, player.getPositionMs());

        player.next();  // Move to track 2
        player.seek(2500);  // Seek to the middle of track 2
        assertEquals(2500, player.getPositionMs());

        player.previous();  // Move back to track 1
        assertEquals(0, player.getPositionMs());  // Position should reset
        assertEquals(track1, player.getCurrentTrack());  // Current track should be track 1
        assertEquals(Main.State.STOPPED, player.getState());  // State should be STOPPED after navigation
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

        player.setVolume(150);  // Volume above max, should clamp to 100
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10);  // Volume below min, should clamp to 0
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(50);
        player.mute();
        assertEquals(50, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());  // Effective volume should be 0 when muted

        player.unmute();
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());  // Effective volume should be the set volume when not muted
    }
}