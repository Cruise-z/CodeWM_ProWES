#include "Score.h"

// Default constructor initializes score to 0
Score::Score()
    : score_(0) {}

// Destructor
Score::~Score() = default;

// Update the score based on the given points
std::string Score::update(int32_t points) {
    score_ += points;
    return "Score updated successfully";
}

// Get the current score
int32_t Score::get_score() const {
    return score_;
}

// Reset the score to zero
std::string Score::reset() {
    score_ = 0;
    return "Score reset successfully";
}