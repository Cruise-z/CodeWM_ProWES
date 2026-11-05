#include "Score.h"

/**
 * @brief Construct a new Score object with default score of 0
 * 
 * Initializes the score to zero at the start of the game.
 */
Score::Score()
    : score_(0) {}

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
 * Increases the current score by the specified amount.
 * 
 * @param points Points to add to the score
 */
void Score::update(int points) {
    score_ += points;
}