import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        MediaTrack track1 = new MediaTrack("t1", "Demo", 1000L);
        MediaTrack track2 = new MediaTrack("t2", "Second Track", 2000L);

        Playlist playlist = new Playlist();
        playlist.add(track1);
        playlist.add(track2);

        Player player = new Player(playlist);
        player.play();
        player.tick(500L); // Play for 500ms
        player.stop();

        player.setVolume(50);
        player.mute();
        player.unmute();

        player.seek(1500L); // Seek to 1500ms
        player.next(); // Move to the next track
        player.previous(); // Move back to the previous track

        player.tick(100L); // Play for 100ms
        player.stop(); // Stop the playback
    }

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
            this.tracks = new ArrayList<>();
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
            return new ArrayList<>(tracks);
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
            this.volume = 50; // Default volume set to 50%
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                if (state == State.PAUSED) {
                    // Resume from paused
                } else {
                    positionMs = 0L; // Rewind to start of the track
                }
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
            positionMs = 0L; // Rewind to start of the track
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex).getDurationMs();
            }
            return 0L;
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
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
                positionMs = 0L; // Rewind to start of the new track
                if (state == State.PAUSED || state == State.PLAYING) {
                    state = State.PAUSED; // Maintain pause/play status
                }
                return true;
            }
            stop(); // End of the playlist
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0L; // Rewind to start of the new track
                if (state == State.PAUSED || state == State.PLAYING) {
                    state = State.PAUSED; // Maintain pause/play status
                }
                return true;
            }
            stop(); // Can't move backwards beyond the first track
            return false;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                long newPosition = seek(positionMs + deltaMs);
                if (newPosition >= getDurationMs()) {
                    if (!next()) {
                        stop(); // End of the playlist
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