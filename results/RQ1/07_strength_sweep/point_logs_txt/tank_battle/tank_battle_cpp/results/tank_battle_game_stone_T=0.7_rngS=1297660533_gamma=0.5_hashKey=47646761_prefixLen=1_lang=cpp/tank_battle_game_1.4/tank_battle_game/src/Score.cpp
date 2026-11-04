#include "Score.h"

Score::Score()
    : score_(0) {}

void Score::update() {
    score_ += 100;
}

int Score::get_score() const {
    return score_;
}