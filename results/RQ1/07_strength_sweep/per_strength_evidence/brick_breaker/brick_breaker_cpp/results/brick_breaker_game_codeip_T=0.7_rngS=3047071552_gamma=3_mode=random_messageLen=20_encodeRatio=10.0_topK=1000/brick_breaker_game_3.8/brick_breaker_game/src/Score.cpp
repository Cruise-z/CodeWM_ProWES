#include "Score.h"

// Constructor implementation
Score::Score(int initialPoints)
    : points(initialPoints) {}

// Update the score by adding pointsEarned to the current score
void Score::update(int pointsEarned) {
    points += pointsEarned;
}

// Get the current score
int Score::getScore() const {
    return points;
}