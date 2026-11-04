#include "Snake.h"
#include "Map.h"
#include <algorithm>
#include <stdexcept>

/**
 * @brief Constructs a new Snake instance with default initial position.
 * 
 * Creates a snake with a single segment at the center of the map.
 */
Snake::Snake() : direction_(RIGHT) {
    // Initialize with a single segment at the center of a default-sized map
    int center_x = Map().get_width() / 2;
    int center_y = Map().get_height() / 2;
    body_.push_back({center_x, center_y});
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

    // Get the current head position
    auto head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction_) {
        case UP:
            head[1] -= 1;
            break;
        case DOWN:
            head[1] += 1;
            break;
        case LEFT:
            head[0] -= 1;
            break;
        case RIGHT:
            head[0] += 1;
            break;
        default:
            // Invalid direction - do nothing
            return;
    }
    
    // Add new head
    body_.insert(body_.begin(), head);
    
    // Remove tail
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
    
    // Add a new segment at the tail position
    auto tail = body_.back();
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
 * @return A vector containing the x and y coordinates of the head segment.
 */
std::vector<int> Snake::get_head_position() const {
    if (body_.empty()) {
        return {};  // Return empty vector if snake has no segments
    }
    return body_.front();
}

/**
 * @brief Sets the direction the snake will move in the next step.
 * 
 * @param direction The new direction for the snake (UP, DOWN, LEFT, RIGHT).
 */
void Snake::set_direction(int direction) {
    // Avoid reversing into itself
    if ((direction_ == UP && direction == DOWN) ||
        (direction_ == DOWN && direction == UP) ||
        (direction_ == LEFT && direction == RIGHT) ||
        (direction_ == RIGHT && direction == LEFT)) {
        return;  // Do not allow 180-degree turns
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
        return false;  // Can't collide with itself if less than 2 segments
    }
    
    auto head = body_.front();
    
    // Check if head position matches any body segment except the head itself
    for (size_t i = 1; i < body_.size(); ++i) {
        if (head == body_[i]) {
            return true;
        }
    }
    
    return false;
}