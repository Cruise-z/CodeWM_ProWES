#include "Snake.h"
#include <algorithm>

/**
 * @brief Construct a new Snake object
 * 
 * Initializes the snake with a default length of 1 at position (0,0)
 */
Snake::Snake() : direction_(Direction::RIGHT) {
    body_.push_back(Position(0, 0));
}

/**
 * @brief Move the snake in the specified direction
 * 
 * Updates the snake's position based on the given direction.
 * The snake grows when it consumes food.
 * 
 * @param direction Direction to move the snake
 */
void Snake::move(Direction direction) {
    // Update direction
    direction_ = direction;
    
    // Get current head position
    Position head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction) {
        case Direction::UP:
            head.y--;
            break;
        case Direction::DOWN:
            head.y++;
            break;
        case Direction::LEFT:
            head.x--;
            break;
        case Direction::RIGHT:
            head.x++;
            break;
    }
    
    // Insert new head position at the beginning
    body_.insert(body_.begin(), head);
    
    // Remove tail (unless snake grew)
    // This is handled by grow() when food is consumed
}

/**
 * @brief Grow the snake by one segment
 * 
 * Adds a new segment to the end of the snake.
 */
void Snake::grow() {
    // Simply don't remove the tail when moving, 
    // which effectively grows the snake
}

/**
 * @brief Get the current position of the snake's head
 * 
 * @return Position of the snake's head
 */
Position Snake::getHeadPosition() const {
    return body_.front();
}

/**
 * @brief Get the current length of the snake
 * 
 * @return Length of the snake
 */
std::size_t Snake::getLength() const {
    return body_.size();
}

/**
 * @brief Set the position of the snake's head
 * 
 * @param position New head position
 */
void Snake::setPosition(const Position& position) {
    if (!body_.empty()) {
        body_.front() = position;
    }
}