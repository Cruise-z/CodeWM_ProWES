/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

#ifndef INCLUDE_SNAKE_H_
#define INCLUDE_SNAKE_H_

#include <vector>
#include <utility>

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, movement, and growth mechanics.
 * It encapsulates the snake's body segments and provides methods for updating
 * its state based on game rules.
 */
class Snake {
public:
    /**
     * @brief Constructs a new Snake instance with default initial state.
     * 
     * Creates a snake with a default initial position and length.
     */
    Snake();

    /**
     * @brief Moves the snake one step in its current direction.
     * 
     * Updates the snake's position by moving it forward according to its
     * current direction. The tail segment is removed, and a new head segment
     * is added at the new position.
     */
    void move();

    /**
     * @brief Causes the snake to grow by adding a new segment.
     * 
     * Increases the snake's length by one segment. The new segment is added
     * at the tail position, effectively extending the snake's body.
     */
    void grow();

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * @return std::pair<int, int> The x,y coordinates of the snake's head.
     */
    std::pair<int, int> get_head_position() const;

    /**
     * @brief Gets the current positions of all snake segments.
     * 
     * @return std::vector<std::pair<int, int>> Vector containing all segment positions.
     */
    std::vector<std::pair<int, int>> get_body_positions() const;

    /**
     * @brief Checks if the snake has collided with itself.
     * 
     * @return bool True if the snake's head has collided with any of its body segments.
     */
    bool check_self_collision() const;

private:
    /// @brief The body segments of the snake represented as (x,y) coordinates
    std::vector<std::pair<int, int>> body_;

    /// @brief The current direction of snake movement
    enum class Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    };
    
    /// @brief Current movement direction of the snake
    Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_