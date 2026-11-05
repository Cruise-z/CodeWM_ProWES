#include "Score.h"

/**
 * @brief Construct a new Score object
 */
Score::Score()
    : current_score(0) {}

/**
 * @brief Update the score
 * 
 * This method increments the score when the bird successfully passes a pipe.
 */
void Score::update() {
    current_score++;
}

/**
 * @brief Get the current score
 * 
 * @return int The current score
 */
int Score::getScore() const {
    return current_score;
}

/**
 * @brief Reset the score to zero
 * 
 * This method resets the score back to zero, typically called at the start of a new game.
 */
void Score::reset() {
    current_score = 0;
}