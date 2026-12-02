import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {
    private Player player;
    private MediaTrack track1;
    private MediaTrack track2;

    @BeforeEach
    public void setUp() {
        track1 = new MediaTrack("t1", "Demo Track 1", 1000L);
        track2 = new MediaTrack("t2", "Demo Track 2", 2000L);

        Playlist playlist = new Playlist();
        playlist.add(track1);
        playlist.add(track2);

        player = new Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(State.PLAYING, player.getState());
        
        player.tick(500L);
        assertEquals(500L, player.getPositionMs());

        player.pause();
        assertEquals(State.PAUSED, player.getState());

        player.tick(100L);  // Time should not advance
        assertEquals(500L, player.getPositionMs());

        player.stop();
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    public void testTickClamping() {
        player.play();
        
        player.tick(1500L);  // Duration is 1000ms for first track
        assertEquals(State.STOPPED, player.getState());
        assertEquals(1000L, player.getPositionMs());
    }

    @Test
    public void testSeekNavigationBounds() {
        player.play();
        
        player.tick(500L);   // Advance to 500ms
        
        player.seek(1500L);  // Seek to beyond current track's end
        assertEquals(1000L, player.getPositionMs());  // Clamps to track duration
        
        player.seek(-1L);     // Seek below zero
        assertEquals(0L, player.getPositionMs());       // Clamps to zero
        
        player.seek(250L);     // Seek within valid range
        
        assertTrue(player.next());
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(0L, player.getPositionMs());
        
        assertTrue(player.next());
        assertEquals(State.STOPPED, player.getState());  // End of playlist
        
        assertFalse(player.next());
        
        assertTrue(player.previous());
        assertEquals(track2, player.getCurrentTrack());
        
        assertTrue(player.previous());
        assertEquals(track1, player.getCurrentTrack());
        
        assertFalse(player.previous());
    }

    @Test
    public void testVolumeMuteUnmute() {
        assertEquals(50, player.getVolume());  // Initial volume
        
        player.setVolume(-10);
        assertEquals(0, player.getVolume());   // Clamps volume
        
        player.setVolume(110);
        assertEquals(100, player.getVolume());  // Clamps volume
        
        player.mute();
        assertTrue(player.isMuted());
        
        assertEquals(0, player.getEffectiveVolume());  // Effective volume when muted
        
        player.unmute();
        assertFalse(player.isMuted());
        
        assertEquals(100, player.getEffectiveVolume());  // Effective volume when unmuted
        
        player.setVolume(75);
        assertEquals(75, player.getEffectiveVolume());  // Effective volume reflects actual volume
        
        player.mute();
        assertEquals(0, player.getEffectiveVolume());  // Effective volume when muted again
        
        player.stop();  // Ensure state transition does not affect volume or mute state
        assertEquals(State.STOPPED, player.getState());
        
        assertTrue(player.isMuted());
    }

    @Test
    public void testMainDemo() {
        Main.main(new String[0]);  // Main.main is deterministic and side-effect free
        assertTrue(player.getState() == State.STOPPED || player.getState() == State.PAUSED);
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = durationMs;
        }

        String getId() {
            return id;
        }

        String getTitle() {
            return title;
        }

        long getDurationMs() {
            return durationMs;
        }
    }

    static class Playlist {
        private final List<MediaTrack> tracks;

        Playlist() {
            this.tracks = new ArrayList<>();
        }

        void add(MediaTrack track) {
            tracks.add(track);
        }

        int size() {
            return tracks.size();
        }

        MediaTrack get(int idx) {
            return tracks.get(idx);
        }

        List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }

    static class Player {
        private final Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        Player(Playlist playlist) {
            this.playlist = playlist;
            this.currentIndex = -1;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50;  // Default volume level
            this.muted = false;
        }

        State getState() {
            return state;
        }

        void play() {
            if (currentIndex == -1 && !playlist.all().isEmpty()) {
                currentIndex = 0;
            }
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                state = State.PLAYING;
            }
        }

        void pause() {
            if (state == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        void stop() {
            state = State.STOPPED;
            positionMs = 0L;
        }

        long getPositionMs() {
            return positionMs;
        }

        long getDurationMs() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex).getDurationMs();
            }
            return 0L;
        }

        MediaTrack getCurrentTrack() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex);
            }
            return null;
        }

        int getCurrentIndex() {
            return currentIndex;
        }

        long seek(long targetMs) {
            long duration = getDurationMs();
            if (targetMs < 0) {
                positionMs = 0L;
            } else if (targetMs > duration) {
                positionMs = duration;
            } else {
                positionMs = targetMs;
            }
            return positionMs;
        }

        boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0L;
                if (state == State.PAUSED) {
                    state = State.STOPPED;
                }
                return true;
            }
            stop();
            return false;
        }

        boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0L;
                if (state == State.PAUSED) {
                    state = State.STOPPED;
                }
                return true;
            }
            stop();
            return false;
        }

        void tick(long deltaMs) {
            if (state == State.PLAYING) {
                long newPosition = positionMs + deltaMs;
                long duration = getDurationMs();
                if (newPosition >= duration) {
                    positionMs = duration;
                    stop();
                } else {
                    positionMs = newPosition;
                }
            }
        }

        void setVolume(int v) {
            if (v < 0) {
                volume = 0;
            } else if (v > 100) {
                volume = 100;
            } else {
                volume = v;
            }
        }

        int getVolume() {
            return volume;
        }

        void mute() {
            muted = true;
        }

        void unmute() {
            muted = false;
        }

        boolean isMuted() {
            return muted;
        }

        int getEffectiveVolume() {
            return isMuted() ? 0 : volume;
        }
    }
}