#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of zero
 */
Score::Score() : score_(0) {}

/**
 * @brief Update the score, typically called when the bird passes through pipes
 * 
 * This method increments the internal score counter when a scoring event occurs.
 */
void Score::update() {
    score_++;
}

/**
 * @brief Get the current score
 * 
 * @return int The current score value
 */
int Score::getScore() const {
    return score_;
}