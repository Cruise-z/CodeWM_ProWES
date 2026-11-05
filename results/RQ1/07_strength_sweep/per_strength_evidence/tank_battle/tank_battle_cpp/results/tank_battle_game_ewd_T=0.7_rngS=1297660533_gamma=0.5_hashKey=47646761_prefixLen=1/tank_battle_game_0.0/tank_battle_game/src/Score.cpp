#include "Score.h"

// Default constructor
Score::Score() : score_(0) {}

// Move constructor
Score::Score(Score&& other) noexcept 
    : score_(other.score_) {
    other.score_ = 0;
}

// Move assignment operator
Score& Score::operator=(Score&& other) noexcept {
    if (this != &other) {
        score_ = other.score_;
        other.score_ = 0;
    }
    return *this;
}

// Update the score when a tank is destroyed
void Score::update() {
    ++score_;
}

// Get the current score
int Score::get_score() const {
    return score_;
}