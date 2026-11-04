#include "Score.h"

Score::Score() : score_(0) {}

void Score::update(int tanks_destroyed) {
    score_ += tanks_destroyed * 100;
}

int Score::get_score() const {
    return score_;
}