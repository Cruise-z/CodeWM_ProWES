#include "Score.h"

Score::Score()
    : score_(0),
      tanks_destroyed_(0) {}

void Score::update(int points) {
    score_ += points;
    if (points > 0) {
        tanks_destroyed_ += 1;
    }
}

int Score::get_score() const {
    return score_;
}

int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}