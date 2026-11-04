/*
 * Score.cpp
 *
 * Implementation of the Score class which manages the player's score in the game.
 * It provides methods for updating and retrieving the current score.
 */

#include "Score.h"

/**
 * @brief Construct a new Score object with an initial score of zero.
 */
Score::Score() : score_(0) {
    // Initialize score to zero
}

/**
 * @brief Update the score by incrementing it by one.
 *
 * This method increases the current score by one point. It should be called
 * when the player successfully scores points (e.g., when the ball hits a brick).
 */
void Score::update() {
    score_ += 1;
}

/**
 * @brief Get the current score value.
 *
 * @return int The current score of the player.
 */
int Score::getValue() const {
    return score_;
}