#include "Score.h"

// Constructor initializes score to zero
Score::Score(int initial_points) : points_(initial_points) {}

// Update the score when a brick is destroyed
void Score::update(const Brick& brick) {
    // For simplicity, we'll award 10 points for each brick destroyed
    // In a more complex game, this could depend on brick type or other factors
    if (!brick.is_destroyed()) {
        points_ += 10;
    }
}

// Get the current score
int Score::get_points() const {
    return points_;
}

// Reset score to initial state
void Score::reset() {
    points_ = 0;
}