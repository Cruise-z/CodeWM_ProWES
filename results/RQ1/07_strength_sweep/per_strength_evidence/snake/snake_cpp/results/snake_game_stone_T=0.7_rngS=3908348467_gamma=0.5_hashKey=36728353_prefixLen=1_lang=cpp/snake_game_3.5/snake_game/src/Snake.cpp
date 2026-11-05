#include "Snake.h"
#include <algorithm>

// Default constructor initializes snake with one segment at position (0,0)
Snake::Snake() : body_{{0, 0}}, current_direction_(Direction::RIGHT) {}

/**
 * Moves the snake in the specified direction
 * @param direction The direction to move the snake
 */
void Snake::move(Direction direction) {
    // Update the current direction
    current_direction_ = direction;
    
    // Calculate new head position based on current direction
    Position new_head = body_.front();
    switch (direction) {
        case Direction::UP:
            new_head.y -= 1;
            break;
        case Direction::DOWN:
            new_head.y += 1;
            break;
        case Direction::LEFT:
            new_head.x -= 1;
            break;
        case Direction::RIGHT:
            new_head.x += 1;
            break;
    }
    
    // Insert new head position at the beginning of the body vector
    body_.insert(body_.begin(), new_head);
}

/**
 * Grows the snake by adding a new segment at the tail
 */
void Snake::grow() {
    // Get the current tail position
    Position tail = body_.back();
    
    // Add a new segment at the tail position
    body_.push_back(tail);
}

/**
 * Gets the current position of the snake's head
 * @return The head position
 */
Position Snake::getPosition() const {
    return body_.front();
}

/**
 * Sets the position of the snake's head
 * @param position The new head position
 */
void Snake::setPosition(const Position& position) {
    if (!body_.empty()) {
        body_.front() = position;
    }
}

/**
 * Gets the current length of the snake
 * @return The snake length
 */
uint16_t Snake::getLength() const {
    return static_cast<uint16_t>(body_.size());
}

/**
 * Checks if the snake collides with itself
 * @return True if collision detected, false otherwise
 */
bool Snake::checkSelfCollision() const {
    // Check if any segment (except the head) occupies the same position as the head
    Position head = body_.front();
    return std::any_of(body_.begin() + 1, body_.end(),
                       [&head](const Position& segment) {
                           return segment == head;
                       });
}