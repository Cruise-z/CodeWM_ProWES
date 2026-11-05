#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of zero.
 */
Score::Score() : score_value(0) {}

/**
 * @brief Update the score by incrementing it.
 * 
 * This method should be called when the bird successfully passes through a pipe.
 */
void Score::update() {
    score_value++;
}

/**
 * @brief Get the current score value.
 * 
 * @return int The current score of the game.
 */
int Score::getScore() const {
    return score_value;
}