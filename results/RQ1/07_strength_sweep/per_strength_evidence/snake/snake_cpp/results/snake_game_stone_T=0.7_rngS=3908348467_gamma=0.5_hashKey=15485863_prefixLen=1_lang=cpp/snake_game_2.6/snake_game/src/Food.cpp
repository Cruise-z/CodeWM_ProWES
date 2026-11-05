#include "Food.h"
#include <random>

/**
 * @brief Constructs a new Food instance with default properties.
 * 
 * Initializes the food at a default position.
 */
Food::Food() 
    : position_(std::make_pair(0, 0))
    , active_(false) {
}

/**
 * @brief Generates new food at a random position on the map.
 * 
 * @param max_x The maximum x-coordinate for food placement.
 * @param max_y The maximum y-coordinate for food placement.
 */
void Food::generate(int max_x, int max_y) {
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis_x(0, max_x - 1);
    std::uniform_int_distribution<> dis_y(0, max_y - 1);
    
    // Generate random position
    position_ = std::make_pair(dis_x(gen), dis_y(gen));
    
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
 * @brief Checks if the food is currently active (not consumed).
 * 
 * @return true if the food is active, false otherwise.
 */
bool Food::isActive() const {
    return active_;
}

/**
 * @brief Gets the position of the food.
 * 
 * @return The coordinates of the food as a pair of integers.
 */
std::pair<int, int> Food::getPosition() const {
    return position_;
}

/**
 * @brief Sets the position of the food.
 * 
 * @param position The new position for the food.
 */
void Food::setPosition(const std::pair<int, int>& position) {
    position_ = position;
}