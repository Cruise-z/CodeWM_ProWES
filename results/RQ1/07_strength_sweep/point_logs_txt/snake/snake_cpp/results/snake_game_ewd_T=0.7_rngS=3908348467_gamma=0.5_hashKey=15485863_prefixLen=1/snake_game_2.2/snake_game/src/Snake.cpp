#include "Snake.h"
#include <algorithm>
#include <stdexcept>

/**
 * @brief Construct a new Snake object
 * 
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake() : positions_{{0, 0}}, current_direction_(Direction::RIGHT) {
    // Initialize with a single segment at origin
}

/**
 * @brief Move the snake in the specified direction
 * 
 * Updates the snake's position by moving one segment in the given direction.
 * 
 * @param direction The direction to move the snake
 */
void Snake::move(Direction direction) {
    if (positions_.empty()) {
        return;
    }

    // Store current head position
    Position head = positions_.front();
    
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
    positions_.insert(positions_.begin(), head);
    
    // Remove tail segment (last element)
    positions_.pop_back();
    
    // Update direction
    current_direction_ = direction;
}

/**
 * @brief Grow the snake by adding a new segment
 * 
 * Increases the snake's length by adding a new segment at the tail.
 */
void Snake::grow() {
    if (positions_.empty()) {
        return;
    }
    
    // Get the last segment (tail)
    Position tail = positions_.back();
    
    // Add new segment at the tail position
    positions_.push_back(tail);
}

/**
 * @brief Get the current position of the snake's head
 * 
 * @return Position of the snake's head
 */
const Position& Snake::getHeadPosition() const {
    if (positions_.empty()) {
        throw std::runtime_error("Snake has no segments");
    }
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
 * @param position New head position
 */
void Snake::setPosition(const Position& position) {
    if (positions_.empty()) {
        positions_.push_back(position);
    } else {
        positions_.front() = position;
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