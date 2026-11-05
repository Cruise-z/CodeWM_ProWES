#include "Score.h"

/**
 * @brief Construct a new Score object with default value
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
 * @param points Points to add to the current score
 */
void Score::update(int points) {
    score_ += points;
}