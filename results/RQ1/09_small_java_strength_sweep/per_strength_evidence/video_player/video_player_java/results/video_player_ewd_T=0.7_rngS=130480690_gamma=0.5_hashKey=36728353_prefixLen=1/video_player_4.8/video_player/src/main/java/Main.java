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
            this.durationMs = Math.max(durationMs, 0);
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

        public Playlist() { }

        public void add(MediaTrack track) {
            tracks.add(track);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int index) {
            if (index < 0 || index >= tracks.size()) {
                throw new IndexOutOfBoundsException("Index out of bounds");
            }
            return tracks.get(index);
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks); // return copy
        }
    }

    static class DeterministicClock {
        private long nowMs;

        public DeterministicClock() { }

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
        private int currentIndex = 0;
        private State state = State.STOPPED;
        private long positionMs = 0L;
        private int volume = 50; // default volume
        private boolean muted = false;

        public Player(Playlist playlist) {
            this.playlist = playlist;
        }

        public State getState() {
            return state;
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex);
            } else {
                throw new IllegalStateException("No tracks available");
            }
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                return getCurrentTrack().getDurationMs();
            } else {
                throw new IllegalStateException("No tracks available");
            }
        }

        public int getVolume() {
            return volume;
        }

        public int getEffectiveVolume() {
            if (muted) return 0;
            else return volume;
        }

        public void setVolume(int volume) {
            this.volume = Math.min(Math.max(volume, 0), 100);
        }

        public void mute() {
            this.muted = true;
        }

        public void unmute() {
            this.muted = false;
        }

        public boolean isMuted() {
            return muted;
        }

        public void play() {
            if (!playlist.all().isEmpty() && !state.equals(State.PLAYING)) {
                state = State.PLAYING;
            }
        }

        public void pause() {
            if (!playlist.all().isEmpty() && !state.equals(State.PAUSED)) {
                state = State.PAUSED;
            }
        }

        public void stop() {
            state = State.STOPPED;
            positionMs = 0L;
            if (!playlist.all().isEmpty())
                currentIndex = 0; // reset index on stop
        }

        public long seek(long targetMs) {
            long newTimeMs = Math.min(Math.max(targetMs, 0L), getDurationMs());
            if (!playlist.all().isEmpty() && !state.equals(State.STOPPED)) {
                this.positionMs = newTimeMs;
            } else { // if stopped or no items, ignore
                this.positionMs = 0L;
            }
            return newTimeMs;
        }

        public boolean next() {
            if (!playlist.all().isEmpty() && playlist.size() - currentIndex <= 1) return false;
            if (!playlist.all().isEmpty() && playlist.size() - currentIndex == 2) { // last element reached
                this.currentIndex++;
                this.state = State.STOPPED; // last element reached
                this.positionMs = 0L;
            } else { // normal case
                this.currentIndex++;
                this.state = State.PLAYING;
            }
            this.positionMs = 0L;
            return true;    
        }

        public boolean previous() {
            if (!playlist.all().isEmpty() && this.currentIndex != 0) { // normal case
                this.currentIndex--; 
                this.state = State.PLAYING;
            } else { // if already first element, ignore
                this.state = State.STOPPED;    
            }  
            this.positionMs = 0L;
            return true;    
        }

        public void tick(long deltaMs) {
            if (!playlist.all().isEmpty() && !state.equals(State.STOPPED)) {
                if (!muted) positionMs += deltaMs;
                if (!playlist.all().isEmpty() && positionMs >= getDurationMs() && !state.equals(State.PAUSED)) {
                    positionMs = 0L;
                    if (!next()) // move to next, stop at the last
                        state = State.STOPPED;    
                }
            } else { // if stopped or no items, ignore
                this.positionMs = 0L;
            } 
        }
    } 
}