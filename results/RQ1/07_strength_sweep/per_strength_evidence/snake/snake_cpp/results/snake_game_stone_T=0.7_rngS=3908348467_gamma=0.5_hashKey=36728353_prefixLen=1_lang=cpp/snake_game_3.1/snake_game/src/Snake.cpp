#include "Snake.h"
#include <algorithm>

/**
 * @brief Construct a new Snake object.
 * 
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake() : body_{{5, 5}}, current_direction_(Direction::RIGHT) {}

/**
 * @brief Move the snake in the specified direction.
 * 
 * Updates the snake's position based on the given direction.
 * The snake's body follows the head position.
 * 
 * @param direction The direction to move the snake.
 */
void Snake::move(Direction direction) {
    // Update the current direction
    current_direction_ = direction;
    
    // Get the current head position
    Point head = body_.front();
    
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
    
    // Insert new head position at the beginning of the body
    body_.insert(body_.begin(), head);
    
    // Remove the last segment (tail) to maintain snake length
    body_.pop_back();
}

/**
 * @brief Grow the snake by adding a new segment.
 * 
 * Increases the snake's length by one segment. The new segment
 * is added at the tail position.
 */
void Snake::grow() {
    // Get the current tail position
    Point tail = body_.back();
    
    // Add a new segment at the tail position
    body_.push_back(tail);
}

/**
 * @brief Get the current position of the snake's head.
 * 
 * @return The position of the snake's head as a Point.
 */
Point Snake::getPosition() const {
    return body_.front();
}

/**
 * @brief Set the position of the snake's head.
 * 
 * @param position The new position for the snake's head.
 */
void Snake::setPosition(const Point& position) {
    // Clear existing body and set new head position
    body_.clear();
    body_.push_back(position);
}

/**
 * @brief Get the current length of the snake.
 * 
 * @return The number of segments in the snake.
 */
size_t Snake::getLength() const {
    return body_.size();
}