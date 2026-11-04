#include "Score.h"

/**
 * @brief Construct a new Score object with initial score of 0
 */
Score::Score()
    : points_(0) {}

/**
 * @brief Update the score by adding points
 * @param points Points to add to the current score
 */
void Score::update(std::uint32_t points) {
    points_ += points;
}

/**
 * @brief Get the current score
 * @return std::uint32_t Current score points
 */
std::uint32_t Score::getPoints() const {
    return points_;
}