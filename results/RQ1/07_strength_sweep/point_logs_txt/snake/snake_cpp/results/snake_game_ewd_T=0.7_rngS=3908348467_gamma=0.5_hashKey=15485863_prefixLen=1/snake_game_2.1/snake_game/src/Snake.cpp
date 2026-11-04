#include "Snake.h"
#include "Map.h"
#include <algorithm>

/**
 * @brief Construct a new Snake object
 */
Snake::Snake() : current_direction_(Direction::RIGHT) {
    // Initialize snake with a single segment at position (0, 0)
    body_.push_back(Position(0, 0));
}

/**
 * @brief Get the current position of the snake's head
 * @return Position of the snake's head
 */
Position Snake::getPosition() const {
    if (body_.empty()) {
        return Position(0, 0);
    }
    return body_[0];
}

/**
 * @brief Get the length of the snake
 * @return Length of the snake
 */
size_t Snake::getLength() const {
    return body_.size();
}

/**
 * @brief Set the position of the snake's head
 * @param pos New position for the snake's head
 */
void Snake::setPosition(const Position& pos) {
    if (!body_.empty()) {
        body_[0] = pos;
    } else {
        body_.push_back(pos);
    }
}

/**
 * @brief Move the snake in the specified direction
 * @param direction Direction to move the snake
 */
void Snake::move(Direction direction) {
    // Store current head position
    Position head_pos = getPosition();
    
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
    
    // Shift all body segments to follow the head
    // Move each segment to the position of the previous segment
    for (size_t i = body_.size() - 1; i > 0; --i) {
        body_[i] = body_[i-1];
    }
    
    // Set new head position
    body_[0] = head_pos;
}

/**
 * @brief Grow the snake by adding a segment at the tail
 */
void Snake::grow() {
    // Get the position of the last segment
    Position tail_pos = body_.back();
    
    // Add new segment at the tail position
    body_.push_back(tail_pos);
}