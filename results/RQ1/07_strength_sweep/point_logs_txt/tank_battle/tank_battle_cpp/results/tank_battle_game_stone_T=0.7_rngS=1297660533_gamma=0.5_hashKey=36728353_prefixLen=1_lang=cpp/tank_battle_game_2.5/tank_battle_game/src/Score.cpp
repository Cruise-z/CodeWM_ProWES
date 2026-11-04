#include "Score.h"

/**
 * @brief Construct a new Score object
 */
Score::Score() : score_(0), tanks_destroyed_(0) {}

/**
 * @brief Destroy the Score object
 */
Score::~Score() {}

/**
 * @brief Update the score when a tank is destroyed
 */
void Score::update() {
    tanks_destroyed_++;
    score_ += 100;  // Each tank destroyed gives 100 points
}

/**
 * @brief Get the current score
 * @return The current score
 */
int Score::getScore() const {
    return score_;
}

/**
 * @brief Get the number of tanks destroyed
 * @return The number of tanks destroyed
 */
int Score::getTanksDestroyed() const {
    return tanks_destroyed_;
}