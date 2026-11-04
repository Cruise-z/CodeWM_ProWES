#include "Score.h"

Score::Score() : score_(0) {}

Score::~Score() = default;

void Score::update() {
    score_++;
}

int Score::GetValue() const {
    return score_;
}