#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of 0
 */
Score::Score() : score_(0), tanks_destroyed_(0) {}

/**
 * @brief Update the score when a tank is destroyed
 * 
 * This method increases the score by a fixed amount when a tank is destroyed.
 */
void Score::update() {
    score_ += 100;  // Fixed increase per tank destroyed
    tanks_destroyed_ += 1;
}

/**
 * @brief Get the current score
 * 
 * @return int The current score value
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Get the number of tanks destroyed
 * 
 * @return int The count of destroyed tanks
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}