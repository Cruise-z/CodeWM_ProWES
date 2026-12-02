import java.util.ArrayList;
import java.util.List;

enum State {
    STOPPED,
    PLAYING,
    PAUSED
}

class Main {
    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("t1", "Demo", 1000);
        playlist.add(track1);
        
        Player player = new Player(playlist);
        player.play();
        player.tick(500);
        player.stop();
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
        private final List<MediaTrack> tracks = new ArrayList<>();

        public Playlist() {}

        public void add(MediaTrack track) {
            tracks.add(track);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx >= 0 && idx < tracks.size()) {
                return tracks.get(idx);
            } else {
                throw new IndexOutOfBoundsException("Index out of bounds");
            }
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
            this.volume = 50; // Default volume set to 50
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (!playlist.all().isEmpty() && positionMs < getCurrentTrack().getDurationMs() && state != State.PLAYING) {
                state = State.PLAYING;
            }
        }

        public void pause() {
            if (state == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        public void stop() {
            if (state != State.STOPPED) {
                state = State.STOPPED;
                resetPositionAndTrack();
            }
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (!playlist.all().isEmpty() && positionMs < getCurrentTrack().getDurationMs()) {
                return getCurrentTrack().getDurationMs();
            } else {
                return 0L;
            }
        }

        public MediaTrack getCurrentTrack() {
            if (!playlist.all().isEmpty() && positionMs < getCurrentTrack().getDurationMs()) {
                return playlist.get(currentIndex);
            } else {
                throw new IllegalStateException("No tracks available or end of playlist reached.");
            }
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (!playlist.all().isEmpty() && positionMs < getCurrentTrack().getDurationMs()) {
                if (targetMs < 0) {
                    positionMs = 0L;
                } else if (targetMs > getCurrentTrack().getDurationMs()) {
                    positionMs = getCurrentTrack().getDurationMs();
                    state = State.STOPPED; // Auto-stop if seek goes beyond track duration
                } else {
                    positionMs = targetMs;
                }
            } else {
                throw new IllegalStateException("Cannot seek, end of playlist reached or no tracks available.");
            }
            return positionMs;
        }

        public boolean next() {
            if (!playlist.all().isEmpty() && currentIndex < playlist.size() - 1) {
                resetPositionAndTrack();
                currentIndex++;
                if (state != State.STOPPED) {
                    state = State.PLAYING;
                }
                return true;
            } else {
                state = State.STOPPED; // Reached end of playlist
                resetPositionAndTrack();
                return false;
            }
        }

        public boolean previous() {
            if (!playlist.all().isEmpty() && currentIndex > 0) {
                resetPositionAndTrack();
                currentIndex--;
                if (state != State.STOPPED) {
                    state = State.PLAYING;
                }
                return true;
            } else {
                resetPositionAndTrack(); // Reached beginning of playlist
                state = State.STOPPED;
                return false;
            }
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                if (positionMs + deltaMs < getCurrentTrack().getDurationMs()) {
                    positionMs += deltaMs;
                } else {
                    positionMs = getCurrentTrack().getDurationMs(); // Reached end of track
                    state = State.STOPPED; // Auto-stop after reaching end of track
                }
            }
        }

        public void setVolume(int v) {
            if (v < 0) {
                volume = 0;
            } else if (v > 100) {
                volume = 100;
            } else {
                volume = v;
            }
        }

        public int getVolume() {
            return volume;
        }

        public void mute() {
            if (!muted) {
                muted = true;
            }
        }

        public void unmute() {
            if (muted) {
                muted = false;
            }
        }

        public boolean isMuted() {
            return muted;
        }

        public int getEffectiveVolume() {
            if (muted) {
                return 0;
            } else {
                return volume;
            }
        }

        private void resetPositionAndTrack() {
            positionMs = 0L;
            // No need to change track unless explicitly navigated
        }
    }
}