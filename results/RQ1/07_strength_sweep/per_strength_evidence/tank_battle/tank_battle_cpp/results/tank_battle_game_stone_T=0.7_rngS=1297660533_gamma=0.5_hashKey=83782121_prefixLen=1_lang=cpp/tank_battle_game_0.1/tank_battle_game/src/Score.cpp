#include "Score.h"

Score::Score() : score(0) {}

void Score::update(int points) {
    score += points;
}

int Score::get_score() const {
    return score;
}