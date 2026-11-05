#include "Score.h"

/**
 * @brief Construct a new Score object
 */
Score::Score()
    : score_(0),
      tanks_destroyed_(0) {}

/**
 * @brief Destroy the Score object
 */
Score::~Score() = default;

/**
 * @brief Update the score when a tank is destroyed
 */
void Score::update() {
    score_ += 100;  // Award 100 points for each tank destroyed
    tanks_destroyed_++;
}

/**
 * @brief Get the current score
 * @return Current score value
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Get the number of tanks destroyed
 * @return Number of tanks destroyed
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}