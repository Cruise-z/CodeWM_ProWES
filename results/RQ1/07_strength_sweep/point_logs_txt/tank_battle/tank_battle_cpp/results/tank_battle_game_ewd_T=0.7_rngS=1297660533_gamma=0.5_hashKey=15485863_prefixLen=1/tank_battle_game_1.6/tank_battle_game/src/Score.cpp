#include "Score.h"

// Constructor initializes score to zero
Score::Score() : score(0) {}

// Update score when a tank is destroyed
void Score::update() {
    score += 100;
}

// Get current score
int Score::get_score() const {
    return score;
}