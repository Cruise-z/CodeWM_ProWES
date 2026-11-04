#include "Paddle.h"

/**
 * @brief Construct a new Paddle object
 * 
 * Initializes the paddle at the bottom center of the screen.
 */
Paddle::Paddle() : position(350, 550), width(100), height(20) {}

/**
 * @brief Get the current position of the paddle
 * 
 * @return std::pair<int, int> The (x, y) position of the paddle
 */
std::pair<int, int> Paddle::getPosition() const {
    return position;
}

/**
 * @brief Set the position of the paddle
 * 
 * @param x The x coordinate
 * @param y The y coordinate
 */
void Paddle::setPosition(int x, int y) {
    position.first = x;
    position.second = y;
}

/**
 * @brief Move the paddle left
 * 
 * Updates the paddle's position to move it left.
 */
void Paddle::moveLeft() {
    position.first -= 10;
}

/**
 * @brief Move the paddle right
 * 
 * Updates the paddle's position to move it right.
 */
void Paddle::moveRight() {
    position.first += 10;
}