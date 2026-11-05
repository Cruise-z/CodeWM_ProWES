#include "Snake.h"
#include "Map.h"
#include <algorithm>
#include <stdexcept>

/**
 * @brief Constructs a new Snake instance with default initial position.
 * 
 * Creates a snake with a single segment at the center of the map.
 */
Snake::Snake()
    : body_({{INITIAL_X, INITIAL_Y}})
    , direction_({1, 0}) {
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position by adding a new head segment and removing the tail segment.
 * The snake moves according to its current direction.
 */
void Snake::move() {
    if (body_.empty()) {
        return;
    }
    
    // Calculate new head position
    std::vector<int> new_head = {
        body_.front()[0] + direction_[0],
        body_.front()[1] + direction_[1]
    };
    
    // Insert new head at the beginning
    body_.insert(body_.begin(), new_head);
    
    // Remove the tail (last segment)
    body_.pop_back();
}

/**
 * @brief Increases the snake's length by adding a new segment.
 * 
 * Called when the snake consumes food. Adds a new segment to the snake's body.
 */
void Snake::grow() {
    if (body_.empty()) {
        return;
    }
    
    // Get the position of the tail
    std::vector<int> tail = body_.back();
    
    // Add new segment at the tail position
    body_.push_back(tail);
}

/**
 * @brief Gets the current length of the snake.
 * 
 * @return The number of segments in the snake's body.
 */
int Snake::get_length() const {
    return static_cast<int>(body_.size());
}

/**
 * @brief Gets the current position of the snake's head.
 * 
 * @return A vector containing the x and y coordinates of the snake's head.
 */
std::vector<int> Snake::get_head_position() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_.front();
}

/**
 * @brief Sets the direction of the snake's movement.
 * 
 * @param direction A vector representing the movement direction (e.g., {1, 0} for right).
 */
void Snake::set_direction(const std::vector<int>& direction) {
    // Avoid 180-degree turns (can't reverse direction)
    if (body_.size() > 1) {
        std::vector<int> opposite_direction = {-direction_[0], -direction_[1]};
        if (direction != opposite_direction) {
            direction_ = direction;
        }
    } else {
        // For the first segment, we can set any direction
        direction_ = direction;
    }
}

/**
 * @brief Gets the current movement direction of the snake.
 * 
 * @return A vector representing the current movement direction.
 */
std::vector<int> Snake::get_direction() const {
    return direction_;
}