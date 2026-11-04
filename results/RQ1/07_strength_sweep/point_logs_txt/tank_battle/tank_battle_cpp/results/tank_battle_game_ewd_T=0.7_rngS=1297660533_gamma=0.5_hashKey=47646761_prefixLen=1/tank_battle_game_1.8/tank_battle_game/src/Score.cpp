#include "Score.h"

Score::Score() : score_(0) {
    // Constructor implementation
}

void Score::update(int points) {
    score_ += points;
}

int Score::get_score() const {
    return score_;
}