#include "Score.h"

// Update the score when a tank is destroyed
void Score::update() {
    score_ += 1;
}

// Get the current score
int Score::get_score() const {
    return score_;
}