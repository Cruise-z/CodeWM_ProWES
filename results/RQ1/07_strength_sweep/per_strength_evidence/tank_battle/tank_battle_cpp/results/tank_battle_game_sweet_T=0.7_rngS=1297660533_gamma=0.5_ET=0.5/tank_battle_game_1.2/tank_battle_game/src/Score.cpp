#include "Score.h"

Score::Score() : current_score(0) {}

void Score::update(int points) {
    current_score += points;
}

int Score::get_score() const {
    return current_score;
}