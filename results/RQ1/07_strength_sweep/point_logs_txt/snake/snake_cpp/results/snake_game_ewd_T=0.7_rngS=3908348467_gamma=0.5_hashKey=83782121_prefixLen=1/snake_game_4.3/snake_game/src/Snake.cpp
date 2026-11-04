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
    : body_(1, {INITIAL_X, INITIAL_Y})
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
    
    // Remove the tail segment
    body_.pop_back();
}

/**
 * @brief Increases the snake's length by adding a new segment.
 * 
 * Called when the snake consumes food. The new segment is added at the tail position.
 */
void Snake::grow() {
    if (body_.empty()) {
        return;
    }
    
    // Get the position of the tail segment
    std::vector<int> tail_position = body_.back();
    
    // Add new segment at the tail position
    body_.push_back(tail_position);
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
 * @return A vector containing the x and y coordinates of the head segment.
 */
std::vector<int> Snake::get_head_position() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_.front();
}

/**
 * @brief Sets the direction for the snake's next move.
 * 
 * @param direction A vector representing the movement direction (e.g., {1, 0} for right).
 */
void Snake::set_direction(const std::vector<int>& direction) {
    // Validate direction vector
    if (direction.size() != 2) {
        throw std::invalid_argument("Direction must be a vector with exactly 2 elements");
    }
    
    // Check if the direction is valid (only horizontal or vertical movements)
    if ((direction[0] != 0 && direction[1] != 0) || 
        (direction[0] == 0 && direction[1] == 0)) {
        throw std::invalid_argument("Direction must be either horizontal or vertical");
    }
    
    // Prevent 180-degree turns (can't reverse into itself)
    if (!direction_.empty()) {
        if (direction[0] == -direction_[0] && direction[1] == -direction_[1]) {
            return; // Ignore invalid reverse direction
        }
    }
    
    direction_ = direction;
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * @return True if the snake's head has intersected with any of its body segments, false otherwise.
 */
bool Snake::check_self_collision() const {
    if (body_.size() < 2) {
        return false;
    }
    
    std::vector<int> head_position = get_head_position();
    
    // Check if head position intersects with any body segment except the head itself
    for (size_t i = 1; i < body_.size(); ++i) {
        if (body_[i] == head_position) {
            return true;
        }
    }
    
    return false;
}