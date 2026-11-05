#include "Score.h"

// Constructor initializes score to zero
Score::Score() : points_(0) {}

// Update method increments the score
void Score::update() {
    points_++;
}

// Getter method for current points
int Score::get_points() const {
    return points_;
}