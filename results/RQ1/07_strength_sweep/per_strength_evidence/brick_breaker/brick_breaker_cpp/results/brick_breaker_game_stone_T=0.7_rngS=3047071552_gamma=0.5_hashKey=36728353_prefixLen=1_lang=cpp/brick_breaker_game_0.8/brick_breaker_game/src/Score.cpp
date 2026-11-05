#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of 0
 * 
 * Initializes the score tracker with a starting score of zero.
 */
Score::Score() : score_(0) {}

/**
 * @brief Get the current score
 * 
 * @return int The current score value
 */
int Score::getScore() const {
    return score_;
}

/**
 * @brief Update the score by adding points
 * 
 * Increases the current score by the specified number of points.
 * 
 * @param points Number of points to add to the score
 */
void Score::update(int points) {
    score_ += points;
}