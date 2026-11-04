#include "Food.h"
#include <random>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a default position.
 */
Food::Food() 
    : position_{0, 0}
    , consumed_{true} {  // Food is initially consumed until generated
}

/**
 * @brief Generates new food at a random position.
 * 
 * Places the food at a new location within the game boundaries.
 * 
 * @param max_x The maximum x-coordinate for food placement
 * @param max_y The maximum y-coordinate for food placement
 */
void Food::generate(int max_x, int max_y) {
    // Create random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis_x(0, max_x - 1);
    std::uniform_int_distribution<> dis_y(0, max_y - 1);
    
    // Generate random position
    position_.first = dis_x(gen);
    position_.second = dis_y(gen);
    
    // Mark food as not consumed
    consumed_ = false;
}

/**
 * @brief Consumes the food item.
 * 
 * Marks the food as consumed, typically used when the snake eats it.
 */
void Food::consume() {
    consumed_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return The coordinates of the food's position
 */
std::pair<int, int> Food::getPosition() const {
    return position_;
}

/**
 * @brief Sets the position of the food.
 * 
 * @param position The new position for the food
 */
void Food::setPosition(const std::pair<int, int>& position) {
    position_ = position;
}

/**
 * @brief Checks if the food is currently consumed.
 * 
 * @return True if the food has been consumed, false otherwise
 */
bool Food::isConsumed() const {
    return consumed_;
}