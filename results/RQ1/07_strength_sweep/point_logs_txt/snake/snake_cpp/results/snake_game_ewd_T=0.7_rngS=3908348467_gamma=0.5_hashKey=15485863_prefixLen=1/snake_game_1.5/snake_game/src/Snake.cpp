#include "Snake.h"
#include <algorithm>

/**
 * @brief Constructs a new Snake instance.
 * 
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake() : current_direction_(Direction::RIGHT) {
    // Initialize snake with a single segment at position (10, 10)
    body_.push_back({10, 10});
}

/**
 * @brief Moves the snake in the specified direction.
 * 
 * Updates the snake's position based on the given direction.
 * The snake's body follows the head position.
 * 
 * @param direction The direction to move the snake.
 */
void Snake::Move(Direction direction) {
    // Update direction
    current_direction_ = direction;
    
    // Get current head position
    Position head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction) {
        case Direction::UP:
            head.second -= 1;
            break;
        case Direction::DOWN:
            head.second += 1;
            break;
        case Direction::LEFT:
            head.first -= 1;
            break;
        case Direction::RIGHT:
            head.first += 1;
            break;
    }
    
    // Insert new head position at the beginning of the body
    body_.insert(body_.begin(), head);
    
    // Remove the last segment (tail) to maintain snake length
    body_.pop_back();
}

/**
 * @brief Grows the snake by one segment.
 * 
 * Increases the snake's length by adding a new segment at the tail.
 * This method should be called when the snake consumes food.
 */
void Snake::Grow() {
    // Get the position of the tail (last element)
    Position tail = body_.back();
    
    // Add new segment at the tail position
    body_.push_back(tail);
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return The position of the snake's head as a pair of integers.
 */
Position Snake::GetHeadPosition() const {
    return body_.front();
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return The number of segments in the snake.
 */
size_t Snake::GetLength() const {
    return body_.size();
}

/**
 * @brief Sets the initial position of the snake.
 * 
 * @param position The new position for the snake's head.
 */
void Snake::SetPosition(const Position& position) {
    // Clear existing body and set new head position
    body_.clear();
    body_.push_back(position);
}