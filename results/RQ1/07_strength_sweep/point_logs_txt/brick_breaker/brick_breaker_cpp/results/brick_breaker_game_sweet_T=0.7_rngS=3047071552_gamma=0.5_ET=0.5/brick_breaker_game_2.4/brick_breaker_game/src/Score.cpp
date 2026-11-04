#include "Score.h"

/**
 * @brief Construct a new Score object with default value
 * 
 * Creates a score object initialized to 0 points.
 */
Score::Score() : points_(0) {}

/**
 * @brief Update the score by adding points
 * 
 * Increases the current score by the specified amount.
 * 
 * @param points Points to add to the current score
 */
void Score::update(int points) {
    points_ += points;
}

/**
 * @brief Get the current score
 * 
 * Returns the total points accumulated so far.
 * 
 * @return int Current score
 */
int Score::getPoints() const {
    return points_;
}