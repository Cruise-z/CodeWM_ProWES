#include "Score.h"

/**
 * @brief Constructs a new Score object with default values
 */
Score::Score()
    : score_(0),
      tanks_destroyed_(0) {
}

/**
 * @brief Destroys the Score object
 */
Score::~Score() {
    // No dynamic memory allocation, so nothing to clean up
}

/**
 * @brief Updates the score based on game events
 * 
 * This method increments the score when a tank is destroyed.
 * The exact scoring rules can be implemented here.
 */
void Score::update() {
    // Increment the number of tanks destroyed
    ++tanks_destroyed_;
    
    // For this basic implementation, each tank destroyed gives 100 points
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