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

        // Advance the playback
        player.tick(500L);
        Assertions.assertEquals(500L, player.getPositionMs());

        // Advance beyond track duration should stop the track
        player.tick(600L); // Total tick = 1100L > Duration = 1000L
        Assertions.assertEquals(Main.State.STOPPED, player.getState());
        Assertions.assertEquals(1000L, player.getPositionMs()); // Clamped to duration

        // Play next track
        player.play();
        Assertions.assertEquals(Main.State.PLAYING, player.getState());
        Assertions.assertEquals(0L, player.getPositionMs()); // Reset position for new track
        Assertions.assertEquals(1500L, player.getDurationMs()); // Duration of track2

        // Advance second track
        player.tick(1600L); // Total tick = 1600L > Duration = 1500L
        Assertions.assertEquals(Main.State.STOPPED, player.getState());
        Assertions.assertEquals(1500L, player.getPositionMs()); // Clamped to duration

        // Player should be stopped after last track
        Assertions.assertEquals(false, player.next());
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
        player.play();

        // Seek within the track bounds
        player.seek(500L);
        Assertions.assertEquals(500L, player.getPositionMs());

        // Seek out of upper bound should clamp to max duration
        player.seek(2000L);
        Assertions.assertEquals(1000L, player.getPositionMs());

        // Seek out of lower bound should clamp to zero
        player.seek(-10L);
        Assertions.assertEquals(0L, player.getPositionMs());

        // Move to the next track
        player.next();
        Assertions.assertEquals(Main.State.PLAYING, player.getState());
        Assertions.assertEquals(0L, player.getPositionMs()); // Position reset to zero

        // Move back to the previous track
        player.previous();
        Assertions.assertEquals(Main.State.PLAYING, player.getState());
        Assertions.assertEquals(0L, player.getPositionMs()); // Position reset to zero

        // Attempting to previous when already at the first track
        Assertions.assertEquals(false, player.previous());
    }

    @Test
    public void testPlayerVolumeAndMute() {
        // Create a playlist
        Main.Playlist playlist = new Main.Playlist();

        // Add media tracks to the playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Initial volume check
        Assertions.assertEquals(100, player.getVolume());

        // Set valid volume level
        player.setVolume(50);
        Assertions.assertEquals(50, player.getVolume());

        // Effective volume when not muted
        Assertions.assertEquals(50, player.getEffectiveVolume());

        // Attempting to set volume below the minimum
        player.setVolume(-1);
        Assertions.assertEquals(0, player.getVolume());

        // Attempting to set volume above the maximum
        player.setVolume(110);
        Assertions.assertEquals(100, player.getVolume());

        // Mute the player
        player.mute();
        Assertions.assertTrue(player.isMuted());

        // Effective volume when muted
        Assertions.assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        Assertions.assertFalse(player.isMuted());

        // Effective volume when unmuted
        Assertions.assertEquals(100, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntryPointRunsCleanly() {
        // This test simply runs the main method to ensure it executes without exceptions
        Main.main(new String[0]);
        Assertions.assertTrue(true); // Main entry point runs successfully
    }
}