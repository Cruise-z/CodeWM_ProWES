#include "Score.h"

/**
 * @brief Construct a new Score object
 * 
 * Initializes the score to zero.
 */
Score::Score() : score_(0) {}

/**
 * @brief Get the current score
 * 
 * @return int Current score value
 */
int Score::getScore() const {
    return score_;
}

/**
 * @brief Update the score by adding points
 * 
 * Adds the specified number of points to the current score.
 * 
 * @param points Number of points to add
 */
void Score::update(int points) {
    score_ += points;
}