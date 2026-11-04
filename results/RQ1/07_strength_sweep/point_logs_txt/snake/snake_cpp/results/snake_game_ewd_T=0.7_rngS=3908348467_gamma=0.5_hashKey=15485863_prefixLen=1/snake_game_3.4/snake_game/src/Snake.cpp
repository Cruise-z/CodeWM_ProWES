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
    // Update direction
    current_direction_ = direction;
    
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
    
    // Remove tail (last segment) to maintain snake length
    body_.pop_back();
}

/**
 * @brief Grow the snake by adding a segment at the tail
 */
void Snake::grow() {
    // Get current tail position
    Position tail = body_.back();
    
    // Add new segment at the tail position
    body_.push_back(tail);
}

/**
 * @brief Get the current position of the snake's head
 * @return Position of the snake's head
 */
Position Snake::getPosition() const {
    if (body_.empty()) {
        return Position(0, 0);
    }
    return body_.front();
}

/**
 * @brief Set the position of the snake's head
 * @param pos New position for the snake's head
 */
void Snake::setPosition(const Position& pos) {
    if (!body_.empty()) {
        body_.front() = pos;
    } else {
        body_.push_back(pos);
    }
}

/**
 * @brief Get the entire body of the snake
 * @return Vector of positions representing the snake's body
 */
std::vector<Position> Snake::getBody() const {
    return body_;
}