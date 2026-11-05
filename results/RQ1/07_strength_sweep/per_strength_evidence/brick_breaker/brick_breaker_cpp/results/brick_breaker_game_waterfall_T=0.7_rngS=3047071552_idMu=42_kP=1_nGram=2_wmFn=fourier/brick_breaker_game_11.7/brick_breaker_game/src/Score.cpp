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
Score::Score() : score_(0) {}

/**
 * @brief Update the score by incrementing it.
 *
 * This method increases the current score by one point. It can be called
 * when a scoring event occurs in the game, such as a brick being destroyed
 * or the ball going past the opponent's paddle.
 */
void Score::update() {
    score_++;
}

/**
 * @brief Get the current score value.
 *
 * @return int The current score of the player.
 */
int Score::getValue() const {
    return score_;
}