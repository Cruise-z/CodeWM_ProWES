#include "Score.h"

/**
 * @brief Construct a new Score object
 */
Score::Score() : score_(0), destroyed_tanks_(0) {}

/**
 * @brief Destroy the Score object
 */
Score::~Score() = default;

/**
 * @brief Update the score when a tank is destroyed
 * 
 * This method increments the score by a fixed amount and increases the count
 * of destroyed tanks.
 */
void Score::update() {
    score_ += kPointsPerTank_;
    destroyed_tanks_++;
}

/**
 * @brief Get the current score
 * 
 * @return int Current score value
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Get the number of tanks destroyed
 * 
 * @return int Number of destroyed tanks
 */
int Score::get_destroyed_tanks() const {
    return destroyed_tanks_;
}