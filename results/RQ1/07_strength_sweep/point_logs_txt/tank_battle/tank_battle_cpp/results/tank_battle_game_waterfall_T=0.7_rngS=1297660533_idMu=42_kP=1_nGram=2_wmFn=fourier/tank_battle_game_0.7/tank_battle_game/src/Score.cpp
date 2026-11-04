#include "Score.h"

// Constructor implementation
Score::Score() : score_(0), destroyed_tanks_(0) {}

// Destructor implementation
Score::~Score() = default;

// Update the score by adding points
void Score::update(int points) {
    score_ += points;
}

// Get the current score
int Score::get_score() const {
    return score_;
}

// Get the number of destroyed tanks
int Score::get_destroyed_tanks() const {
    return destroyed_tanks_;
}

// Record that a tank has been destroyed
void Score::destroy_tank() {
    destroyed_tanks_++;
}