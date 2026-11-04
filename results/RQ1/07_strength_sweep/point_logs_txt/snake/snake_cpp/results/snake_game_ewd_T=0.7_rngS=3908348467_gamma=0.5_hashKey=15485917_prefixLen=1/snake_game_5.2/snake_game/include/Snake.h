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
 * This class manages the snake's position, growth, and movement logic.
 */
class Snake {
 public:
    /**
     * @brief Constructs a new Snake instance.
     * 
     * @param initial_position The starting position of the snake's head
     */
    explicit Snake(std::pair<int, int> initial_position);

    /**
     * @brief Moves the snake in the specified direction.
     * 
     * Updates the snake's position by moving its head one step in the given
     * direction while keeping the body segments in their relative positions.
     * 
     * @param direction The direction to move the snake
     */
    void move(Direction direction);

    /**
     * @brief Makes the snake grow by adding a new segment at its tail.
     * 
     * This method is typically called when the snake consumes food.
     */
    void grow();

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * @return std::pair<int, int> The coordinates of the snake's head
     */
    std::pair<int, int> get_head_position() const;

    /**
     * @brief Gets all positions of the snake's body segments.
     * 
     * @return std::vector<std::pair<int, int>> Vector containing all body segment positions
     */
    std::vector<std::pair<int, int>> get_body_positions() const;

 private:
    /// @brief The snake's body segments, with head at index 0
    std::vector<std::pair<int, int>> body_;
};

#endif  // INCLUDE_SNAKE_H_