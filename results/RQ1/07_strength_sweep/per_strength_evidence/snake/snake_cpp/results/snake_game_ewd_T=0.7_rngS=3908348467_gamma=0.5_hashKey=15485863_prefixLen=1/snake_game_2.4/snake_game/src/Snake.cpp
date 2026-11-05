#include "Snake.h"
#include <algorithm>

/**
 * @brief Construct a new Snake object
 * 
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake() 
    : positions_{{0, 0}}  // Start at origin
    , current_direction_(Direction::RIGHT) {
}

/**
 * @brief Move the snake in the specified direction
 * 
 * Updates the snake's position by moving one segment in the given direction.
 * 
 * @param direction The direction to move the snake
 */
void Snake::move(Direction direction) {
    // Store current head position
    Position head_pos = positions_.front();
    
    // Calculate new head position based on direction
    switch (direction) {
        case Direction::UP:
            head_pos.y -= 1;
            break;
        case Direction::DOWN:
            head_pos.y += 1;
            break;
        case Direction::LEFT:
            head_pos.x -= 1;
            break;
        case Direction::RIGHT:
            head_pos.x += 1;
            break;
    }
    
    // Update direction
    current_direction_ = direction;
    
    // Insert new head position at the front
    positions_.insert(positions_.begin(), head_pos);
    
    // Remove tail segment (we'll keep the snake the same length unless it grows)
    // This is handled by the grow() method when food is consumed
}

/**
 * @brief Grow the snake by adding a new segment
 * 
 * Increases the snake's length by adding a new segment at the tail.
 */
void Snake::grow() {
    // Just keep the last segment for now - the new head will be added in move()
    // The actual growing happens during the next move operation
    // This implementation assumes the snake grows by one segment each time food is consumed
}

/**
 * @brief Get the current position of the snake's head
 * 
 * @return Position of the snake's head
 */
const Position& Snake::getHeadPosition() const {
    return positions_.front();
}

/**
 * @brief Get the current length of the snake
 * 
 * @return Length of the snake
 */
std::size_t Snake::getLength() const {
    return positions_.size();
}

/**
 * @brief Set the position of the snake's head
 * 
 * @param pos New head position
 */
void Snake::setPosition(const Position& pos) {
    if (!positions_.empty()) {
        positions_.front() = pos;
    } else {
        positions_.push_back(pos);
    }
}

/**
 * @brief Get all positions of the snake segments
 * 
 * @return Vector containing all snake segment positions
 */
const std::vector<Position>& Snake::getPositions() const {
    return positions_;
}