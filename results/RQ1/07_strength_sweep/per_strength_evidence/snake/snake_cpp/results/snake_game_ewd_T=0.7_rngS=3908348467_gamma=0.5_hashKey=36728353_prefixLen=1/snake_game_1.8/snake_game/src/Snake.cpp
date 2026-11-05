#include "Snake.h"
#include "Map.h"
#include <algorithm>

/**
 * @brief Constructs a new Snake instance with default initial position and direction.
 */
Snake::Snake() : current_direction_(Direction::RIGHT) {
    // Initialize snake with default length at center of map
    int start_x = 10;
    int start_y = 10;
    
    for (int i = 0; i < INITIAL_LENGTH_; ++i) {
        body_.push_back(Position(start_x - i, start_y));
    }
}

/**
 * @brief Moves the snake one step in its current direction.
 */
void Snake::Move() {
    if (body_.empty()) return;
    
    // Save current head position
    Position new_head = body_.front();
    
    // Calculate new head position based on direction
    switch (current_direction_) {
        case Direction::UP:
            new_head.y += 1;
            break;
        case Direction::DOWN:
            new_head.y -= 1;
            break;
        case Direction::LEFT:
            new_head.x -= 1;
            break;
        case Direction::RIGHT:
            new_head.x += 1;
            break;
    }
    
    // Insert new head position at beginning
    body_.insert(body_.begin(), new_head);
    
    // Remove tail segment (unless growing)
    body_.pop_back();
}

/**
 * @brief Changes the direction of the snake.
 * @param direction New direction for the snake
 */
void Snake::ChangeDirection(Direction direction) {
    // Prevent 180-degree turns
    if ((direction == Direction::UP && current_direction_ != Direction::DOWN) ||
        (direction == Direction::DOWN && current_direction_ != Direction::UP) ||
        (direction == Direction::LEFT && current_direction_ != Direction::RIGHT) ||
        (direction == Direction::RIGHT && current_direction_ != Direction::LEFT)) {
        current_direction_ = direction;
    }
}

/**
 * @brief Gets the current head position of the snake.
 * @return Position of the snake's head
 */
Position Snake::GetHeadPosition() const {
    if (body_.empty()) {
        return Position(0, 0);
    }
    return body_.front();
}

/**
 * @brief Gets all body segment positions of the snake.
 * @return Vector of positions representing the snake's body
 */
std::vector<Position> Snake::GetBodyPositions() const {
    return body_;
}

/**
 * @brief Makes the snake grow by adding a new segment at the tail.
 */
void Snake::Grow() {
    if (body_.empty()) return;
    
    // Add new segment at the tail position
    Position tail = body_.back();
    body_.push_back(tail);
}

/**
 * @brief Checks if the snake has collided with itself.
 * @return True if collision occurred, false otherwise
 */
bool Snake::HasSelfCollision() const {
    if (body_.size() < 2) return false;
    
    Position head = body_.front();
    
    // Check if head collides with any body segment (excluding head itself)
    for (size_t i = 1; i < body_.size(); ++i) {
        if (head.x == body_[i].x && head.y == body_[i].y) {
            return true;
        }
    }
    
    return false;
}