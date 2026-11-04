#include "Score.h"

Score::Score()
    : score_(0),
      destroyed_tanks_(0) {}

void Score::update() {
    score_ += 100;  // Increase score by 100 points
    destroyed_tanks_++;  // Increment destroyed tanks counter
}

int Score::get_score() const {
    return score_;
}

int Score::get_destroyed_tanks() const {
    return destroyed_tanks_;
}