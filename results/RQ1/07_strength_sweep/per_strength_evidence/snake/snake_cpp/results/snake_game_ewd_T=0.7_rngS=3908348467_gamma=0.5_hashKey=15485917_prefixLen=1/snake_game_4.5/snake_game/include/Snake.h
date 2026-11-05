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
 * @brief Direction of snake movement
 */
enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

/**
 * @brief Represents the snake in the Snake game.
 * 
 * This class manages the snake's position, length, and movement logic.
 * It provides methods for moving the snake and growing its body.
 */
class Snake {
 public:
    /**
     * @brief Constructs a new Snake instance.
     * 
     * Initializes the snake with a starting position.
     * 
     * @param start_position The initial position of the snake's head
     */
    explicit Snake(std::pair<int, int> start_position);

    /**
     * @brief Moves the snake in the specified direction.
     * 
     * Updates the snake's position by moving its head one step in the given
     * direction. The rest of the body follows the head.
     * 
     * @param direction The direction to move the snake
     */
    void move(Direction direction);

    /**
     * @brief Grows the snake by adding a new segment at the tail.
     * 
     * This method is called when the snake consumes food, increasing its
     * length by one segment.
     */
    void grow();

    /**
     * @brief Gets the current length of the snake.
     * 
     * @return The number of segments in the snake
     */
    int get_length() const;

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * @return The coordinates of the snake's head as a pair (x, y)
     */
    std::pair<int, int> get_head_position() const;

    /**
     * @brief Gets all positions of the snake's body segments.
     * 
     * @return A vector containing all body segment positions
     */
    std::vector<std::pair<int, int>> get_body_positions() const;

 private:
    /// @brief The snake's body segments represented as coordinates
    std::vector<std::pair<int, int>> body_;

    /// @brief The direction the snake is currently moving
    Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_