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
 */
void Score::update() {
    score_ += 100;  // Award 100 points for destroying a tank
    tanks_destroyed_++;
}

/**
 * @brief Get the current score
 * @return The current score value
 */
int Score::getScore() const {
    return score_;
}

/**
 * @brief Get the number of tanks destroyed
 * @return The count of destroyed tanks
 */
int Score::getTanksDestroyed() const {
    return tanks_destroyed_;
}