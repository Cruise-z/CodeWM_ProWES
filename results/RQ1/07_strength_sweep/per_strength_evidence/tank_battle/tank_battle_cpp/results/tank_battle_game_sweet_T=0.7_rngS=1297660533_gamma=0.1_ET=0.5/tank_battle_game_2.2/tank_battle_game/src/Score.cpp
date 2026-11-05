#include "Score.h"

Score::Score() 
    : score_(0), destroyed_tanks_(0) {
    // Default constructor initializes score to zero and destroyed tanks count to zero
}

void Score::update() {
    // Increase score by a fixed amount (e.g., 100 points) and increment destroyed tanks count
    score_ += 100;
    destroyed_tanks_ += 1;
}

int Score::get_score() const {
    return score_;
}

int Score::get_destroyed_tanks() const {
    return destroyed_tanks_;
}