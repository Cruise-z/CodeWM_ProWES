#include "Food.h"

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a default position at (0, 0).
 */
Food::Food() : x_(0), y_(0), active_(false) {}

/**
 * @brief Generates new food at a random position.
 * 
 * @param max_x The maximum x coordinate for food placement.
 * @param max_y The maximum y coordinate for food placement.
 */
void Food::generate(int max_x, int max_y) {
    // Generate random position within bounds
    x_ = rand() % (max_x + 1);
    y_ = rand() % (max_y + 1);
    active_ = true;
}

/**
 * @brief Consumes the food, typically called when the snake eats it.
 * 
 * This method resets the food to an invalid position after consumption.
 */
void Food::consume() {
    active_ = false;
}

/**
 * @brief Gets the current x position of the food.
 * 
 * @return The x coordinate of the food.
 */
int Food::getX() const {
    return x_;
}

/**
 * @brief Gets the current y position of the food.
 * 
 * @return The y coordinate of the food.
 */
int Food::getY() const {
    return y_;
}

/**
 * @brief Sets the position of the food.
 * 
 * @param x The new x coordinate.
 * @param y The new y coordinate.
 */
void Food::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Checks if the food is currently active (i.e., not consumed).
 * 
 * @return true if the food is active, false otherwise.
 */
bool Food::isActive() const {
    return active_;
}