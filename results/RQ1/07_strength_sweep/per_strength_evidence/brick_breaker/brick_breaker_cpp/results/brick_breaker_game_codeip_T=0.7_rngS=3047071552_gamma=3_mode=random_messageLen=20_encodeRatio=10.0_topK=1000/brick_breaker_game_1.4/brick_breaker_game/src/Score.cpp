#include "Score.h"

Score::Score(int initialPoints)
    : points(initialPoints) {}

void Score::update(int pointsToAdd) {
    points += pointsToAdd;
}

int Score::getPoints() const {
    return points;
}