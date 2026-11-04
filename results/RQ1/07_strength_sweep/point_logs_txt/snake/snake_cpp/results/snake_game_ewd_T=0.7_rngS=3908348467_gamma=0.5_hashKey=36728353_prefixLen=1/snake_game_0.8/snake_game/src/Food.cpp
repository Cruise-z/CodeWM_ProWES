#include "Food.h"

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a default position.
 */
Food::Food() 
    : position_({0, 0}),
      available_(false) {
}

/**
 * @brief Generates new food at the specified position.
 * 
 * @param position The coordinates where the food should be generated.
 */
void Food::generate(std::pair<int, int> position) {
    position_ = position;
    available_ = true;
}

/**
 * @brief Consumes the current food.
 * 
 * Marks the food as consumed, typically used when the snake eats it.
 */
void Food::consume() {
    available_ = false;
}

/**
 * @brief Checks if food is currently available.
 * 
 * @return True if food exists, false otherwise.
 */
bool Food::isAvailable() const {
    return available_;
}

/**
 * @brief Gets the food's position.
 * 
 * @return The coordinates of the food's position.
 */
std::pair<int, int> Food::getPosition() const {
    return position_;
}