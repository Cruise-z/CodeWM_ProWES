#include "Score.h"

/**
 * @brief Construct a new Score object
 * 
 * Initializes the score to zero and sets the destroyed tank count to zero.
 */
Score::Score() : score_(0), tanks_destroyed_(0) {}

/**
 * @brief Destroy the Score object
 */
Score::~Score() {}

/**
 * @brief Update the score based on game events
 * 
 * This method increases the score when a tank is destroyed.
 * The exact point value per tank can be adjusted as needed.
 */
void Score::update() {
    score_ += 100;  // Award 100 points for each tank destroyed
    tanks_destroyed_++;
}

/**
 * @brief Get the current score
 * 
 * @return int The current score
 */
int Score::get_score() const {
    return score_;
}

/**
 * @brief Get the number of tanks destroyed
 * 
 * @return int The number of tanks destroyed
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed_;
}