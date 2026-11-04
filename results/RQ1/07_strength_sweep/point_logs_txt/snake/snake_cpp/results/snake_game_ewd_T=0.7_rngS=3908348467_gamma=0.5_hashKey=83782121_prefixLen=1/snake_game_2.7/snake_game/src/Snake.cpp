#include "Snake.h"
#include "Map.h"
#include <stdexcept>

/**
 * @brief Constructs a new Snake instance with default initial position.
 * 
 * Creates a snake with a single segment at the center of the map.
 */
Snake::Snake() 
    : direction_({1, 0}) {  // Default direction: moving right
    // Initialize with a single segment at the default position
    body_.push_back({INITIAL_X, INITIAL_Y});
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position by adding a new head segment and removing the tail segment.
 * The snake moves according to its current direction.
 */
void Snake::move() {
    if (body_.empty()) {
        return;  // Nothing to move
    }
    
    // Calculate new head position based on current direction
    std::vector<int> new_head = {
        body_.front()[0] + direction_[0],
        body_.front()[1] + direction_[1]
    };
    
    // Insert new head at the beginning
    body_.insert(body_.begin(), new_head);
    
    // Remove the tail segment (last element)
    body_.pop_back();
}

/**
 * @brief Increases the snake's length by adding a new segment.
 * 
 * Called when the snake consumes food. Adds a new segment to the snake's body.
 */
void Snake::grow() {
    // Get the position of the tail segment
    std::vector<int> tail_position = body_.back();
    
    // Add a new segment at the tail position (effectively extending the snake)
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
 * @return A vector containing the x and y coordinates of the snake's head.
 */
std::vector<int> Snake::get_head_position() const {
    if (body_.empty()) {
        return {0, 0};  // Return default position if snake is empty
    }
    return body_.front();
}

/**
 * @brief Sets the direction of the snake's movement.
 * 
 * @param direction A vector representing the movement direction (e.g., {1, 0} for right).
 */
void Snake::set_direction(const std::vector<int>& direction) {
    // Validate direction vector (should be normalized or zero)
    if (direction.size() != 2) {
        throw std::invalid_argument("Direction must be a vector with exactly 2 elements");
    }
    
    // Avoid 180-degree turns (can't reverse direction)
    if (direction_[0] == -direction[0] && direction_[1] == -direction[1]) {
        return;  // Do nothing if trying to reverse
    }
    
    direction_ = direction;
}

/**
 * @brief Gets the current movement direction of the snake.
 * 
 * @return A vector representing the current movement direction.
 */
std::vector<int> Snake::get_direction() const {
    return direction_;
}