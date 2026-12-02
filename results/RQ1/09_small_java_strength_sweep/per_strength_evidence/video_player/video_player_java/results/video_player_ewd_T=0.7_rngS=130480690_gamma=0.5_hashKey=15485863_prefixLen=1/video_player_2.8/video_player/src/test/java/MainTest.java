import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MainTest {

    @Test
    public void testPlayerPlayAndTick() {
        // Create a playlist
        Main.Playlist playlist = new Main.Playlist();

        // Add media tracks to the playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 1500);
        playlist.add(track1);
        playlist.add(track2);

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Initial state check
        Assertions.assertEquals(Main.State.STOPPED, player.getState());
        Assertions.assertEquals(0L, player.getPositionMs());

        // Play the playlist
        player.play();
        Assertions.assertEquals(Main.State.PLAYING, player.getState());

        // Advance the playback by 500ms
        player.tick(500L);
        Assertions.assertEquals(500L, player.getPositionMs());

        // Advance the playback beyond the track duration should stop the player
        player.tick(600L); // 500L (current) + 600L (delta) > 1000L (duration)
        Assertions.assertEquals(1000L, player.getPositionMs());
        Assertions.assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerSeekAndNavigation() {
        // Create a playlist
        Main.Playlist playlist = new Main.Playlist();

        // Add media tracks to the playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 1500);
        playlist.add(track1);
        playlist.add(track2);

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Seek to a valid position
        player.seek(500L);
        Assertions.assertEquals(500L, player.getPositionMs());

        // Seek to a position outside the track duration should clamp to the end
        player.seek(2000L);
        Assertions.assertEquals(1000L, player.getPositionMs());

        // Seek to a negative position should clamp to the start
        player.seek(-100L);
        Assertions.assertEquals(0L, player.getPositionMs());

        // Move to the next track
        Assertions.assertTrue(player.next());
        Assertions.assertEquals(1, player.getCurrentIndex());
        Assertions.assertEquals(0L, player.getPositionMs()); // Reset position

        // Move to the previous track
        Assertions.assertTrue(player.previous());
        Assertions.assertEquals(0, player.getCurrentIndex());
        Assertions.assertEquals(0L, player.getPositionMs()); // Reset position

        // Attempt to move to the previous track from the first track
        Assertions.assertFalse(player.previous());
        Assertions.assertEquals(0, player.getCurrentIndex());

        // Attempt to move to the next track from the last track
        player.tick(1500L); // Play until end
        player.stop(); // Ensure state is stopped after reaching end
        Assertions.assertTrue(player.next());
        Assertions.assertEquals(1, player.getCurrentIndex());
        Assertions.assertEquals(0L, player.getPositionMs()); // Reset position
        Assertions.assertFalse(player.next());
        Assertions.assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testPlayerVolumeControl() {
        // Create a playlist
        Main.Playlist playlist = new Main.Playlist();

        // Add media track to the playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Initial volume check
        Assertions.assertEquals(50, player.getVolume());
        Assertions.assertEquals(50, player.getEffectiveVolume());

        // Set a valid volume level
        player.setVolume(75);
        Assertions.assertEquals(75, player.getVolume());
        Assertions.assertEquals(75, player.getEffectiveVolume());

        // Set a volume level below the minimum
        player.setVolume(-10);
        Assertions.assertEquals(0, player.getVolume()); // Clamps to min
        Assertions.assertEquals(0, player.getEffectiveVolume());

        // Set a volume level above the maximum
        player.setVolume(110);
        Assertions.assertEquals(100, player.getVolume()); // Clamps to max
        Assertions.assertEquals(100, player.getEffectiveVolume());

        // Mute the player
        player.mute();
        Assertions.assertTrue(player.isMuted());
        Assertions.assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        Assertions.assertFalse(player.isMuted());
        Assertions.assertEquals(100, player.getEffectiveVolume());

        // Attempt to set volume while muted
        player.setVolume(50);
        Assertions.assertEquals(50, player.getVolume());
        Assertions.assertEquals(0, player.getEffectiveVolume()); // Still muted
    }

    @Test
    public void testMainEntryPoint() {
        // The main method does not have any side effects and simply runs a demo.
        // We can't directly test the state changes here as it's internal, but we ensure
        // it runs without exceptions.
        Main.main(new String[0]);
        // Since there's no output or state to verify directly in the main method,
        // we consider the absence of exceptions as a successful pass.
        Assertions.assertTrue(true, "Main method ran successfully without exceptions.");
    }
}