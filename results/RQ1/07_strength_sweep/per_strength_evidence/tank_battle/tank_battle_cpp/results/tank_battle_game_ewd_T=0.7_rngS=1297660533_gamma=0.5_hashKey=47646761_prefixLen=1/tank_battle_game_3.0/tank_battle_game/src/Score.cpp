#include "Score.h"

/**
 * @brief Constructs a new Score object with initial score of zero.
 */
Score::Score() : tanks_destroyed_(0) {}

/**
 * @brief Updates the score when a tank is destroyed.
 */
void Score::update() {
    tanks_destroyed_++;
}

/**
 * @brief Gets the current number of tanks destroyed.
 * 
 * @return The number of tanks destroyed.
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}