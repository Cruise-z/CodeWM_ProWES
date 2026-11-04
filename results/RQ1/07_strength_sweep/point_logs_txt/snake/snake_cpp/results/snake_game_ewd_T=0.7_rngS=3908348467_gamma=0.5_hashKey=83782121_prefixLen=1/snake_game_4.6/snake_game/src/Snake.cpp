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
    : direction_(RIGHT),
      body_({{INITIAL_X, INITIAL_Y}}) {
    // Initialize snake with one segment at center of map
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

    // Calculate new head position based on direction
    std::vector<int> new_head = body_.front();
    switch (direction_) {
        case UP:
            new_head[1] -= 1;
            break;
        case DOWN:
            new_head[1] += 1;
            break;
        case LEFT:
            new_head[0] -= 1;
            break;
        case RIGHT:
            new_head[0] += 1;
            break;
        default:
            // Invalid direction - do nothing
            return;
    }

    // Insert new head at beginning
    body_.insert(body_.begin(), new_head);
    
    // Remove tail segment (last element)
    body_.pop_back();
}

/**
 * @brief Increases the snake's length by adding a new segment.
 * 
 * Called when the snake consumes food. The new segment is added at the tail position.
 */
void Snake::grow() {
    if (body_.empty()) {
        return;  // Nothing to grow
    }
    
    // Add new segment at the tail position (last element)
    body_.push_back(body_.back());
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
 * @brief Gets the snake's current head position.
 * 
 * @return A vector containing the x and y coordinates of the snake's head.
 */
std::vector<int> Snake::get_head_position() const {
    if (body_.empty()) {
        return {0, 0};  // Return default position if empty
    }
    return body_.front();
}

/**
 * @brief Sets the snake's movement direction.
 * 
 * @param direction The new direction for the snake (UP, DOWN, LEFT, RIGHT).
 */
void Snake::set_direction(int direction) {
    // Avoid 180-degree turns (can't reverse directly)
    if ((direction_ == UP && direction != DOWN) ||
        (direction_ == DOWN && direction != UP) ||
        (direction_ == LEFT && direction != RIGHT) ||
        (direction_ == RIGHT && direction != LEFT)) {
        direction_ = direction;
    }
}

/**
 * @brief Gets the snake's current movement direction.
 * 
 * @return The current direction of the snake.
 */
int Snake::get_direction() const {
    return direction_;
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * @return True if the snake's head has intersected with any of its body segments; false otherwise.
 */
bool Snake::check_self_collision() const {
    if (body_.size() < 2) {
        return false;  // No self-collision possible with less than 2 segments
    }
    
    const auto& head = body_.front();
    // Compare head position with all body segments except the head itself
    for (size_t i = 1; i < body_.size(); ++i) {
        if (head == body_[i]) {
            return true;
        }
    }
    return false;
}