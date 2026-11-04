#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of 0
 */
Score::Score()
    : score_(0),
      tanks_destroyed_(0) {
}

/**
 * @brief Destroy the Score object
 */
Score::~Score() {
    // Destructor is empty as no dynamic memory is allocated
    // This maintains consistency with the header declaration
}

/**
 * @brief Update the score based on game events
 * 
 * This method increments the score when a tank is destroyed or other scoring events occur.
 * The exact scoring rules can be implemented here.
 */
void Score::update() {
    // For this simplified implementation, we'll increment the score by 100 points
    // each time a tank is destroyed
    score_ += 100;
    tanks_destroyed_++;
}

/**
 * @brief Get the current score
 * 
 * @return int The current score value
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Get the number of tanks destroyed
 * 
 * @return int The count of destroyed tanks
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}