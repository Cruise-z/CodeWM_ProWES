import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Player player;
    private MediaTrack track1;
    private MediaTrack track2;

    @BeforeEach
    public void setUp() {
        Playlist playlist = new Playlist();
        track1 = new MediaTrack("t1", "Demo Track 1", 1000L);
        track2 = new MediaTrack("t2", "Demo Track 2", 2000L);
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

        player.tick(100L);
        assertEquals(500L, player.getPositionMs()); // Time does not advance while paused

        player.stop();
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());   // Position is reset to 0
    }

    @Test
    public void testTickWithEndOfTrack() {
        player.play();
        player.tick(1100L); // Exceeds track duration
        assertEquals(State.STOPPED, player.getState());
        assertEquals(1000L, player.getPositionMs());
    }

    @Test
    public void testSeekBounds() {
        player.seek(-1L); // Seeking below 0
        assertEquals(0L, player.getPositionMs());

        player.seek(1100L); // Seeking beyond duration
        assertEquals(1000L, player.getPositionMs());

        player.seek(500L); // Valid seek
        assertEquals(500L, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        assertFalse(player.previous()); // Previous on first track
        assertEquals(0, player.getCurrentIndex());

        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());

        assertFalse(player.next()); // Next on last track
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());

        player.stop();
        assertFalse(player.next());
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeMuteUnmute() {
        player.setVolume(50);
        assertEquals(50, player.getVolume());

        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(110); // Clamping above 100
        assertEquals(100, player.getVolume());

        player.setVolume(-10); // Clamping below 0
        assertEquals(0, player.getVolume());

        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(75); // Effective volume still 0 while muted
        assertEquals(75, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntryPoint() {
        Main.main(new String[0]); // Just check that it runs cleanly
        assertTrue(true); // This assert is just to ensure the main method doesn't throw exceptions
    }

    // Nested classes from Main.java to keep the structure as per the requirement
    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = durationMs;
        }

        public String getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

        public long getDurationMs() {
            return durationMs;
        }
    }

    static class Playlist {
        private final List<MediaTrack> tracks;

        public Playlist() {
            this.tracks = new java.util.ArrayList<>();
        }

        public void add(MediaTrack track) {
            tracks.add(track);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            return tracks.get(idx);
        }

        public List<MediaTrack> all() {
            return new java.util.ArrayList<>(tracks);
        }
    }

    static class DeterministicClock {
        private long nowMs;

        public DeterministicClock() {
            this.nowMs = 0L;
        }

        public long now() {
            return nowMs;
        }

        public void reset() {
            nowMs = 0L;
        }

        public long advance(long deltaMs) {
            nowMs += deltaMs;
            return nowMs;
        }
    }

    static class Player {
        private final Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist playlist) {
            this.playlist = playlist;
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 100;
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentIndex < playlist.size()) {
                state = State.PLAYING;
            }
        }

        public void pause() {
            if (state == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        public void stop() {
            state = State.STOPPED;
            positionMs = 0L;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex < playlist.size()) {
                return playlist.get(currentIndex).getDurationMs();
            }
            return 0L;
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex < playlist.size()) {
                return playlist.get(currentIndex);
            }
            return null;
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            long duration = getDurationMs();
            positionMs = Math.max(0L, Math.min(duration, targetMs));
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0L;
                return true;
            }
            stop();
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0L;
                return true;
            }
            stop();
            return false;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                long newPosition = seek(positionMs + deltaMs);
                if (newPosition >= getDurationMs()) {
                    if (!next()) {
                        stop();
                    }
                }
            }
        }

        public void setVolume(int v) {
            volume = Math.max(0, Math.min(100, v));
        }

        public int getVolume() {
            return volume;
        }

        public void mute() {
            muted = true;
        }

        public void unmute() {
            muted = false;
        }

        public boolean isMuted() {
            return muted;
        }

        public int getEffectiveVolume() {
            return isMuted() ? 0 : volume;
        }
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}