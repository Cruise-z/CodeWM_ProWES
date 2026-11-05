#include "Score.h"

/**
 * @brief Constructs a new Score instance with default values
 */
Score::Score() : score_(0), tanks_destroyed_(0) {}

/**
 * @brief Updates the score based on game events
 * 
 * This method handles score updates, such as awarding points for 
 * destroying tanks or completing objectives.
 */
void Score::update() {
    score_ += 100;  // Award 100 points for each tank destroyed
    tanks_destroyed_++;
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