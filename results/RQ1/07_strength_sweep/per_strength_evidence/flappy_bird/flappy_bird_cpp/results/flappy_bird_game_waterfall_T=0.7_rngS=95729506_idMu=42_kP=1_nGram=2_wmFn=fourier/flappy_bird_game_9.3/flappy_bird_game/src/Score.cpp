#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of zero
 */
Score::Score() : score(0) {
    // Initialize score to zero
}

/**
 * @brief Update the score when the bird successfully passes a pipe
 * 
 * Increments the internal score counter by one each time this method is called.
 */
void Score::update() {
    score++;
}

/**
 * @brief Get the current score
 * 
 * @return int The current score value
 */
int Score::GetScore() const {
    return score;
}