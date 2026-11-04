#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of zero
 */
Score::Score() : score_(0) {}

/**
 * @brief Destroy the Score object
 */
Score::~Score() = default;

/**
 * @brief Update the score based on the number of tanks destroyed
 * 
 * Each tank destroyed adds 100 points to the score.
 * 
 * @param tanks_destroyed Number of tanks destroyed (default is 1)
 */
void Score::update(int tanks_destroyed) {
    score_ += tanks_destroyed * 100;
}

/**
 * @brief Reset the score to zero
 */
void Score::reset() {
    score_ = 0;
}

/**
 * @brief Get the current score
 * 
 * @return int Current score value
 */
int Score::get_score() const {
    return score_;
}