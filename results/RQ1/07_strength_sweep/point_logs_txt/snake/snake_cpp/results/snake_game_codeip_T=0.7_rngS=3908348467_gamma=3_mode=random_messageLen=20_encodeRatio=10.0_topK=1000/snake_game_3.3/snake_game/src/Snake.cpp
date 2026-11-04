#include "Snake.h"
#include <stdexcept>

/**
 * @brief Construct a new Snake object
 * 
 * Initializes the snake with a default starting position and length.
 */
Snake::Snake() 
    : current_direction_(Direction::RIGHT) {
    // Initialize with a single segment at position (0, 0)
    body_.push_back(Position(0, 0));
}

/**
 * @brief Destroy the Snake object
 */
Snake::~Snake() = default;

/**
 * @brief Move the snake in the specified direction
 * 
 * Updates the snake's head position based on the given direction.
 * The body segments follow the head's movement.
 * 
 * @param direction The direction to move the snake
 */
void Snake::move(Direction direction) {
    if (body_.empty()) {
        return;
    }
    
    // Store the current head position
    Position head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction) {
        case Direction::UP:
            head.y += 1;
            break;
        case Direction::DOWN:
            head.y -= 1;
            break;
        case Direction::LEFT:
            head.x -= 1;
            break;
        case Direction::RIGHT:
            head.x += 1;
            break;
    }
    
    // Update direction
    current_direction_ = direction;
    
    // Insert new head position at the beginning of the body
    body_.insert(body_.begin(), head);
    
    // Remove the tail segment (unless we're growing)
    if (body_.size() > 1) {
        body_.pop_back();
    }
}

/**
 * @brief Grow the snake by adding a new segment
 * 
 * Increases the snake's length by one segment, typically called when the snake eats food.
 */
void Snake::grow() {
    if (body_.empty()) {
        return;
    }
    
    // Add a new segment at the tail position
    Position tail = body_.back();
    body_.push_back(tail);
}

/**
 * @brief Get the current position of the snake's head
 * 
 * @return Position The current head position
 */
Position Snake::get_position() const {
    if (body_.empty()) {
        throw std::runtime_error("Snake has no body segments");
    }
    return body_.front();
}

/**
 * @brief Get the current length of the snake
 * 
 * @return size_t The number of segments in the snake
 */
size_t Snake::get_length() const {
    return body_.size();
}

/**
 * @brief Reset the snake to its initial state
 * 
 * Clears the snake's body and resets it to the default starting position and length.
 */
void Snake::reset() {
    body_.clear();
    body_.push_back(Position(0, 0));
    current_direction_ = Direction::RIGHT;
}