#include "Score.h"

Score::Score() : points(0) {}

void Score::update(int pointsEarned) {
    points += pointsEarned;
}

int Score::getPoints() const {
    return points;
}