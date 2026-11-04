#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of 0
 */
Score::Score()
    : score_(0), tanks_destroyed_(0) {}

/**
 * @brief Update the score when a tank is destroyed
 * 
 * @param points Points awarded for destroying a tank
 */
void Score::update(int points) {
    score_ += points;
    tanks_destroyed_++;
}

/**
 * @brief Get the current score
 * 
 * @return int Current score
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Get the number of tanks destroyed
 * 
 * @return int Number of tanks destroyed
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}