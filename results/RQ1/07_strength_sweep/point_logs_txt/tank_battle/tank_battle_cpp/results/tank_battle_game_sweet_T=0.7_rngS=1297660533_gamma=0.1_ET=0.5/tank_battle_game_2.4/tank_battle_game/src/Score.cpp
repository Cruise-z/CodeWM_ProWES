#include "Score.h"

// Constructor implementation - initializes score to 0 and destroyed_tanks to 0
Score::Score() : score_(0), destroyed_tanks_(0) {}

// Update the score when a tank is destroyed
void Score::update() {
    score_ += 100;  // Increase score by 100 points
    destroyed_tanks_++;  // Increment the count of destroyed tanks
}

// Get the current score
int Score::get_score() const {
    return score_;
}

// Get the number of tanks destroyed
int Score::get_destroyed_tanks() const {
    return destroyed_tanks_;
}