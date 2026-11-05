#include "Score.h"

/**
 * @brief Construct a new Score object with zero points
 * 
 * Initializes the score to zero points.
 */
Score::Score()
    : points_(0) {}

/**
 * @brief Update the score by adding points
 * 
 * Adds the specified number of points to the current score.
 * 
 * @param points Points to add to the score
 */
void Score::update(int points) {
    points_ += points;
}

/**
 * @brief Get the current score
 * 
 * @return int Current score points
 */
int Score::getPoints() const {
    return points_;
}