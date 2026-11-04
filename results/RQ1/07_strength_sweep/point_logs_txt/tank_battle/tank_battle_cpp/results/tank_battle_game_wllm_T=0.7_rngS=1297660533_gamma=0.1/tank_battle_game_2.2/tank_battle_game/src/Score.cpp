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
 * @param tanks_destroyed Number of tanks destroyed in the event
 */
void Score::update(int tanks_destroyed) {
    // Assuming each tank destroyed gives 100 points
    score_ += tanks_destroyed * 100;
}

/**
 * @brief Get the current score
 * 
 * @return int The current score
 */
int Score::get_score() const {
    return score_;
}