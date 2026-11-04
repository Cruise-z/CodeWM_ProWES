#include "Score.h"

Score::Score() 
    : score_(0) {}

void Score::update() {
    score_++;
}

int Score::getScore() const {
    return score_;
}