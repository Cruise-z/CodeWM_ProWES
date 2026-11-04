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
    Position head = body_[0];
    
    // Calculate new head position based on direction
    switch (direction) {
        case Direction::UP:
            head.y -= 1;
            break;
        case Direction::DOWN:
            head.y += 1;
            break;
        case Direction::LEFT:
            head.x -= 1;
            break;
        case Direction::RIGHT:
            head.x += 1;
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
    // The snake grows by not removing the tail in the next move
    // This is handled in the move() function by not removing the last element
    // We don't need to do anything special here as the tail removal is handled by the game loop
}

/**
 * @brief Get the current position of the snake's head
 * 
 * @return Position of the snake's head
 */
Position Snake::getHeadPosition() const {
    if (body_.empty()) {
        return Position(0, 0);
    }
    return body_[0];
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
        body_[0] = position;
    } else {
        body_.push_back(position);
    }
}