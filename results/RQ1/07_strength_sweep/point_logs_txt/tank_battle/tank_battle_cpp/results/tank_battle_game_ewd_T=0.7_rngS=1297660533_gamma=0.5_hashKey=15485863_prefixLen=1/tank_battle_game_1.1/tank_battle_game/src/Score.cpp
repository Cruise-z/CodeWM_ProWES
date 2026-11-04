#include "Score.h"

/**
 * @brief Construct a new Score object
 */
Score::Score() : score_(0), tanks_destroyed_(0) {}

/**
 * @brief Destroy the Score object
 */
Score::~Score() = default;

/**
 * @brief Update the score when a tank is destroyed
 * 
 * @param points Points to add to the score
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
int Score::getScore() const {
    return score_;
}

/**
 * @brief Get the number of tanks destroyed
 * 
 * @return int Number of tanks destroyed
 */
int Score::getTanksDestroyed() const {
    return tanks_destroyed_;
}