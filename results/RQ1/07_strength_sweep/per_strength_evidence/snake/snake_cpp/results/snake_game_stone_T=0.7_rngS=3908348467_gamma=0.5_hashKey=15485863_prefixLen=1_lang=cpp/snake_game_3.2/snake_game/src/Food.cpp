#include "Food.h"
#include <random>

/**
 * @brief Constructs a new Food instance with default properties.
 * 
 * Initializes the food with a default position.
 */
Food::Food() : active_(false) {
    // Food is initially inactive and positioned at (0, 0)
    position_ = {0, 0};
}

/**
 * @brief Generates food at a random valid position on the map.
 * 
 * @param map_width Width of the game map.
 * @param map_height Height of the game map.
 */
void Food::generate(int map_width, int map_height) {
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis_x(0, map_width - 1);
    std::uniform_int_distribution<> dis_y(0, map_height - 1);
    
    // Generate random position within map bounds
    position_ = {dis_x(gen), dis_y(gen)};
    
    // Mark food as active
    active_ = true;
}

/**
 * @brief Consumes the food, removing it from the game.
 * 
 * This method is called when the snake collides with the food.
 */
void Food::consume() {
    // Mark food as inactive
    active_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return A pair representing the x and y coordinates of the food position.
 */
std::pair<int, int> Food::getPosition() const {
    return position_;
}

/**
 * @brief Checks if the food is currently active (not consumed).
 * 
 * @return True if the food is active, false otherwise.
 */
bool Food::isActive() const {
    return active_;
}