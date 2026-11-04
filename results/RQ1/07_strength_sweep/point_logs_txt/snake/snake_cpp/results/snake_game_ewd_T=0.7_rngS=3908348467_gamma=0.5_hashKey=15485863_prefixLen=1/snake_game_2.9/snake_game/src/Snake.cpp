#include "Snake.h"
#include <algorithm>

/**
 * @brief Construct a new Snake object
 */
Snake::Snake() : current_direction_(Direction::RIGHT) {
    // Initialize snake with a single segment at the origin
    body_.push_back(Position(0, 0));
}

/**
 * @brief Move the snake in the specified direction
 * @param direction Direction to move the snake
 */
void Snake::move(Direction direction) {
    // Store current head position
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
    
    // Insert new head position at the beginning of the body
    body_.insert(body_.begin(), head);
    
    // Remove the last segment (tail) to maintain snake length
    body_.pop_back();
    
    // Update current direction
    current_direction_ = direction;
}

/**
 * @brief Grow the snake by adding a segment at the tail
 */
void Snake::grow() {
    // Get the position of the tail (last element)
    Position tail = body_.back();
    
    // Add a new segment at the tail position
    body_.push_back(tail);
}

/**
 * @brief Get the current position of the snake's head
 * @return Position of the snake's head
 */
Position Snake::getPosition() const {
    // Return the position of the first segment (head)
    return body_[0];
}

/**
 * @brief Set the position of the snake's head
 * @param pos New position for the snake's head
 */
void Snake::setPosition(const Position& pos) {
    // Replace the head position
    body_[0] = pos;
}

/**
 * @brief Get the entire body of the snake
 * @return Vector of positions representing the snake's body
 */
std::vector<Position> Snake::getBody() const {
    return body_;
}