#include "Score.h"

// Constructor initializes score to zero
Score::Score() : score_(0) {}

// Copy constructor
Score::Score(const Score& other) : score_(other.score_) {}

// Assignment operator
Score& Score::operator=(const Score& other) {
    if (this != &other) {
        score_ = other.score_;
    }
    return *this;
}

// Move constructor
Score::Score(Score&& other) noexcept : score_(other.score_) {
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

// Update the score by adding points
void Score::update(int points) {
    score_ += points;
}

// Get the current score
int Score::get_score() const {
    return score_;
}