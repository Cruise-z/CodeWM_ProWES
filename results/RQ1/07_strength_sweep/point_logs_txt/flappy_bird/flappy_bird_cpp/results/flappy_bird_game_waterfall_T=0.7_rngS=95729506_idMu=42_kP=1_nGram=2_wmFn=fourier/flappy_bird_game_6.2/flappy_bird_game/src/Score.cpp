#include "Score.h"

/**
 * @brief Construct a new Score object
 * 
 * Initializes the score to zero
 */
Score::Score() : score(0) {}

/**
 * @brief Update the score when the bird passes a pipe
 * 
 * Increases the score by one point
 */
void Score::update() {
    score++;
}

/**
 * @brief Get the current score
 * 
 * @return int The current score value
 */
int Score::getScore() const {
    return score;
}