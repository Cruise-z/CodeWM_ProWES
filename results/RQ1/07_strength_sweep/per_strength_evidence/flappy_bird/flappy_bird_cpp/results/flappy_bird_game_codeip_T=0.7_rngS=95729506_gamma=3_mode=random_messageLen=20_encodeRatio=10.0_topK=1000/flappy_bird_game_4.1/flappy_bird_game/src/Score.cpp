#include "Score.h"

Score::Score()
    : score_(0) {}

void Score::update() {
    score_++;
}

int Score::getValue() const {
    return score_;
}