#include "Score.h"

// Constructor implementation
Score::Score() 
    : score_(0), 
      tanks_destroyed_(0) {
}

// Destructor implementation
Score::~Score() = default;

// Update the score based on a successful hit
void Score::update(int points) {
    score_ += points;
    tanks_destroyed_++;
}

// Get the current score
int Score::get_score() const {
    return score_;
}

// Get the number of tanks destroyed
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}