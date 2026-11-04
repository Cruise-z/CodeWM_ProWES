#include "Score.h"

/**
 * @brief Constructs a new Score instance with initial score of 0
 */
Score::Score()
    : score_(0),
      tanks_destroyed_(0) {}

/**
 * @brief Updates the score when a tank is destroyed
 * @param points The number of points to add to the score
 */
void Score::update(int points) {
    score_ += points;
    tanks_destroyed_++;
}

/**
 * @brief Gets the current score
 * @return The current score
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Gets the number of tanks destroyed
 * @return The number of tanks destroyed
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}