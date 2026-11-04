#include "Score.h"

Score::Score() : currentScore(0) {}

void Score::update() {
    currentScore++;
}

int Score::getScore() const {
    return currentScore;
}