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
 * Updates the paddle's position to move it leftward.
 */
void Paddle::moveLeft() {
    position.first -= 10;
}

/**
 * @brief Move the paddle right
 * 
 * Updates the paddle's position to move it rightward.
 */
void Paddle::moveRight() {
    position.first += 10;
}

/**
 * @brief Get the width of the paddle
 * 
 * @return int The width of the paddle
 */
int Paddle::getWidth() const {
    return width;
}

/**
 * @brief Get the height of the paddle
 * 
 * @return int The height of the paddle
 */
int Paddle::getHeight() const {
    return height;
}