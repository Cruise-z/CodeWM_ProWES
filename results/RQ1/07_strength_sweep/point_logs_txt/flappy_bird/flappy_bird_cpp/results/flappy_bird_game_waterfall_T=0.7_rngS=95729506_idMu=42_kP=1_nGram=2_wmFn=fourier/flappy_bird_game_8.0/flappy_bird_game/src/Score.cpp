#include "Score.h"

/**
 * @brief Construct a new Score object
 * 
 * Initializes the score to zero.
 */
Score::Score() : score_(0) {}

/**
 * @brief Update the score
 * 
 * Increments the score by one point. This method should be called
 * when the bird successfully passes a pipe.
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