#include "Score.h"

/**
 * @brief Construct a new Score object
 */
Score::Score() : score_(kInitialScore_) {}

/**
 * @brief Destroy the Score object
 */
Score::~Score() = default;

/**
 * @brief Update the score
 * 
 * This method updates the score, typically called when the bird
 * passes through a pipe successfully.
 */
void Score::update() {
    score_++;
}

/**
 * @brief Get the current score
 * 
 * @return int The current score value
 */
int Score::get_score() const {
    return score_;
}