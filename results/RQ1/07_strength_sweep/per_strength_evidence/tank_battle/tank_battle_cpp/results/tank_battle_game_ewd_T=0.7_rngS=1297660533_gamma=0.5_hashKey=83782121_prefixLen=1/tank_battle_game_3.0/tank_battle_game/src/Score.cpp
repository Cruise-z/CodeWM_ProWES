#include "Score.h"

/**
 * @brief Constructs a new Score object
 * 
 * Initializes the score to zero and sets the destroyed tanks count to zero.
 */
Score::Score() : score_(0), tanks_destroyed_(0) {}

/**
 * @brief Updates the score
 * 
 * Increases the score based on game events such as destroying an enemy tank.
 * This method should be called whenever a scoring event occurs.
 */
void Score::update() {
    // Increment the number of tanks destroyed
    tanks_destroyed_++;
    
    // Increase the score by a fixed amount (e.g., 100 points per tank)
    score_ += 100;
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
 * @return The number of enemy tanks destroyed
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}