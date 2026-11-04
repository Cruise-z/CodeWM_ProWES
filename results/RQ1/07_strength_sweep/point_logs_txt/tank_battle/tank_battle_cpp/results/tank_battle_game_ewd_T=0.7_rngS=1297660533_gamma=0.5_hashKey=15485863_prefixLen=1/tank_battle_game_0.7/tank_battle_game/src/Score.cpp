#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of 0
 */
Score::Score()
    : score_(0),           ///< Initial score is 0
      tanks_destroyed_(0) { ///< Initial tanks destroyed count is 0
}

/**
 * @brief Destroy the Score object
 */
Score::~Score() = default;

/**
 * @brief Update the score when a tank is destroyed
 */
void Score::update() {
    score_ += 100;          ///< Increase score by 100 points
    tanks_destroyed_++;     ///< Increment tanks destroyed counter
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