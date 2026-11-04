#include "Score.h"

/// @brief Construct a new Score object with initial score of zero
Score::Score() : points_(0) {}

/// @brief Update the score by adding points
/// @param points Points to add to the current score
void Score::update(int points) {
    points_ += points;
}

/// @brief Get the current score
/// @return Current score points
int Score::getPoints() const {
    return points_;
}