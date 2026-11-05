#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of 0
 */
Score::Score() : score_(0) {}

/**
 * @brief Destroy the Score object
 */
Score::~Score() = default;

/**
 * @brief Update the score based on the number of tanks destroyed
 * @param tanks_destroyed Number of tanks destroyed
 */
void Score::update(int tanks_destroyed) {
    score_ += tanks_destroyed * 100;  // Each tank destroyed gives 100 points
}

/**
 * @brief Get the current score
 * @return Current score value
 */
int Score::get_score() const {
    return score_;
}