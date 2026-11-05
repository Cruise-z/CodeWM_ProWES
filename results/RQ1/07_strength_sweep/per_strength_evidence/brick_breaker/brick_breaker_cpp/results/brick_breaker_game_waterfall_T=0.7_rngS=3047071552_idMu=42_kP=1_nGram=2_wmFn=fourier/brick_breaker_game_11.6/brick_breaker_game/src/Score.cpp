/*
 * Score.cpp
 *
 * Implementation of the Score class which manages the player's score
 * in the Pong game. It provides methods to update the score and retrieve
 * the current score value.
 */

#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of zero.
 */
Score::Score() : score_(0) {
    // Constructor initializes score to zero
}

/**
 * @brief Update the score by incrementing it.
 *
 * This method increases the current score by one point. It should be called
 * when a scoring event occurs (e.g., brick destroyed, point scored).
 */
void Score::update() {
    score_++;
}

/**
 * @brief Get the current score value.
 *
 * @return int Current score of the player.
 */
int Score::getValue() const {
    return score_;
}