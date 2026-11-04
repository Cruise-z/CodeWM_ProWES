#include "Score.h"

/**
 * @brief Construct a new Score object
 * 
 * Initializes the score to zero and sets the tank count to zero.
 */
Score::Score() : points(0), tanks_destroyed(0) {}

/**
 * @brief Destroy the Score object
 */
Score::~Score() {}

/**
 * @brief Update the score
 * 
 * Increases the score by a specified amount. This method is typically
 * called when a tank is destroyed.
 * 
 * @param points_to_add The number of points to add to the current score
 */
void Score::update(int points_to_add) {
    points += points_to_add;
    tanks_destroyed++;
}

/**
 * @brief Get the current score
 * 
 * @return int The current score
 */
int Score::get_score() const {
    return points;
}

/**
 * @brief Get the number of tanks destroyed
 * 
 * @return int The number of tanks destroyed
 */
int Score::get_tanks_destroyed() const {
    return tanks_destroyed;
}