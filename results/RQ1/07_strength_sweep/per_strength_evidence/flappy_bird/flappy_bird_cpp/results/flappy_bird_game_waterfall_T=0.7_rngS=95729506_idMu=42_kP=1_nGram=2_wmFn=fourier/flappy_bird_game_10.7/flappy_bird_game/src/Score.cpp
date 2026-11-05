#include "Score.h"

/**
 * @brief Construct a new Score object.
 * 
 * Initializes the score to zero.
 */
Score::Score() : score(0) {}

/**
 * @brief Destroy the Score object.
 */
Score::~Score() = default;

/**
 * @brief Update the score when the bird passes a pipe.
 * 
 * This method increments the score when a pipe is successfully passed.
 */
void Score::update() {
    score++;
}

/**
 * @brief Get the current score.
 * 
 * @return int The current game score.
 */
int Score::getScore() const {
    return score;
}