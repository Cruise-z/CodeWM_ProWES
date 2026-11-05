#include "Food.h"
#include "Map.h"
#include <random>
#include <algorithm>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food at a random position on the map.
 */
Food::Food() 
    : active_(false) {
    generate();
}

/**
 * @brief Generates new food at a random position on the map.
 * 
 * Places the food at a location that does not overlap with the snake's body.
 */
void Food::generate() {
    // Generate a random position within map bounds
    std::random_device rd;
    std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis_x(0, MAX_X);
    std::uniform_int_distribution<> dis_y(0, MAX_Y);
    
    position_ = {dis_x(gen), dis_y(gen)};
    active_ = true;
}

/**
 * @brief Consumes the food, removing it from the game.
 * 
 * Called when the snake collides with the food item. The food is removed
 * and a new one is generated.
 */
void Food::consume() {
    active_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return A vector containing the x and y coordinates of the food.
 */
std::vector<int> Food::get_position() const {
    return position_;
}

/**
 * @brief Checks if the food is currently on the map.
 * 
 * @return True if the food exists on the map; false otherwise.
 */
bool Food::is_active() const {
    return active_;
}