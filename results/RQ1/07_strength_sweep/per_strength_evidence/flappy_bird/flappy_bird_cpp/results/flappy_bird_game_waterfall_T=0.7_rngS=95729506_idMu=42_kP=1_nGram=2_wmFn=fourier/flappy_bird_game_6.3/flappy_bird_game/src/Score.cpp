#include "Score.h"

/**
 * @brief Construct a new Score object
 * 
 * Initializes the score to zero.
 */
Score::Score() : score_value(0) {}

/**
 * @brief Update the score
 * 
 * Increments the score by one point. This method should be called
 * when the bird successfully passes through a pipe.
 */
void Score::update() {
    score_value++;
}

/**
 * @brief Get the current score
 * 
 * @return int The current score value
 */
int Score::getScore() const {
    return score_value;
}