#include "Score.h"

Score::Score() : points(0) {}

void Score::update() {
    points++;
}

int Score::getScore() const {
    return points;
}