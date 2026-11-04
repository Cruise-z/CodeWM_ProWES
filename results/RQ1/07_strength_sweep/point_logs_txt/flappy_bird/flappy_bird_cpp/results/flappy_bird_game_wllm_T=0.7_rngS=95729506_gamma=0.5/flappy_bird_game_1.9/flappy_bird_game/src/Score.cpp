#include "Score.h"

/**
 * @brief Construct a new Score object
 */
Score::Score()
    : score_(0) {}  // Initialize score to zero

/**
 * @brief Update the score
 * 
 * This method increments the score when the bird passes a pipe.
 */
void Score::update() {
    score_++;  // Increment score by 1
}

/**
 * @brief Get the current score
 * 
 * @return int The current score
 */
int Score::getScore() const {
    return score_;
}

/**
 * @brief Reset the score to zero
 */
void Score::reset() {
    score_ = 0;
}