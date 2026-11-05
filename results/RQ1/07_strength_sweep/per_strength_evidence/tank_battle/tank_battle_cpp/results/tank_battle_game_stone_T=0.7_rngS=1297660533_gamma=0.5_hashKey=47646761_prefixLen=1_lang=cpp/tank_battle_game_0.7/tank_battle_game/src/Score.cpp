#include "Score.h"

// Constructor initializes score to zero
Score::Score() : current_score(0) {}

// Move constructor
Score::Score(Score&& other) noexcept 
    : current_score(other.current_score) {
    other.current_score = 0;
}

// Move assignment operator
Score& Score::operator=(Score&& other) noexcept {
    if (this != &other) {
        current_score = other.current_score;
        other.current_score = 0;
    }
    return *this;
}

// Get current score
int Score::get_score() const {
    return current_score;
}

// Update score by adding points
void Score::update(int points) {
    current_score += points;
}