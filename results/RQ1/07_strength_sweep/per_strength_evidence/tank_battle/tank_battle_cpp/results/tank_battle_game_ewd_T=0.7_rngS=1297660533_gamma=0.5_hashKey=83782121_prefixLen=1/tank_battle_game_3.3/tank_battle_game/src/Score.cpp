#include "Score.h"

/**
 * @brief Constructs a new Score instance with default values
 */
Score::Score()
    : score_(0),
      tanks_destroyed_(0) {
}

/**
 * @brief Destroys the Score instance
 */
Score::~Score() {
    // Destructor implementation - currently empty as no dynamic allocation
    // is performed in the basic implementation
}

/**
 * @brief Updates the score based on game events
 * 
 * This method increments the score when a tank is destroyed.
 * The exact scoring rules can be implemented here.
 */
void Score::update() {
    ++tanks_destroyed_;
    score_ += 100; // Example scoring rule: 100 points per tank destroyed
}

/**
 * @brief Gets the current score
 * 
 * @return The current score value
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Gets the number of tanks destroyed
 * 
 * @return The count of destroyed tanks
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}