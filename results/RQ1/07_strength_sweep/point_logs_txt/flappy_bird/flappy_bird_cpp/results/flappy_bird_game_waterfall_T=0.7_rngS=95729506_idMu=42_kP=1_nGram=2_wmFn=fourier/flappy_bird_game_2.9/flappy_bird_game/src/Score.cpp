#include "Score.h"

Score::Score(int initial_score) : score_(initial_score) {}

void Score::update() {
    score_++;
}

int Score::getScore() const {
    return score_;
}