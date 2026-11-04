#include "Score.h"
#include <cmath>

/**
 * @brief Constructs a new Score instance with default values
 */
Score::Score()
    : score_(0),
      tanks_destroyed_(0) {
    // Initialize score and tanks destroyed count to zero
}

/**
 * @brief Destroys the Score instance
 */
Score::~Score() {
    // No dynamic allocation in this implementation, so nothing to clean up
}

/**
 * @brief Updates the score based on game events
 * 
 * This method increments the score when a tank is destroyed.
 * The exact scoring mechanism can be customized based on game rules.
 */
void Score::update() {
    // Increment the number of tanks destroyed
    ++tanks_destroyed_;
    
    // Increment the score by a fixed amount (e.g., 100 points per tank)
    score_ += 100;
}

/**
 * @brief Gets the current score
 * 
 * @return The current score as an integer
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Gets the number of tanks destroyed
 * 
 * @return The number of tanks destroyed as an integer
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}