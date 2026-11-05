#include "Score.h"

Score::Score() : score_(0) {}

Score::~Score() = default;

int Score::get_score() const {
    return score_;
}

void Score::update(int points) {
    score_ += points;
}