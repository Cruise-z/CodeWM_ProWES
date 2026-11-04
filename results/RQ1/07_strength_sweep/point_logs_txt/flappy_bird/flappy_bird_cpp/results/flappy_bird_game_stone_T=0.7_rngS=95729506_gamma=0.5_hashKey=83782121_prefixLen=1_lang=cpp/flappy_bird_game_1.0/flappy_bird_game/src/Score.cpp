#include "Score.h"

// Constructor initializes score to zero
Score::Score() : current_score(0) {}

// Update method increments the score by 1
void Score::update() {
    current_score++;
}

// getScore returns the current score
int Score::getScore() const {
    return current_score;
}