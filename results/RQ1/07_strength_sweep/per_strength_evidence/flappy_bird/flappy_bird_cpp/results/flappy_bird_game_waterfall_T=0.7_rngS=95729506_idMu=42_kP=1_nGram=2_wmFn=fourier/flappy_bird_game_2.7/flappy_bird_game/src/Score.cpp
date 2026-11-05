#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of zero.
 */
Score::Score() : score_(0) {}

/**
 * @brief Update the score when the bird passes through a pipe.
 * 
 * This method increments the score when the bird successfully navigates
 * through a pair of pipes.
 */
void Score::update() {
    score_++;
}

/**
 * @brief Get the current score.
 * 
 * @return int The current score value.
 */
int Score::GetScore() const {
    return score_;
}