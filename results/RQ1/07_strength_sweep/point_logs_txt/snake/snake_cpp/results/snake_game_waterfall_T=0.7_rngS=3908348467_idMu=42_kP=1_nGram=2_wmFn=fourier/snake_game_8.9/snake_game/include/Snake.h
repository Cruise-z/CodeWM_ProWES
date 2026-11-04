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
 * @brief Represents the snake in the Snake game.
 *
 * This class manages the snake's position, growth, and movement.
 */
class Snake {
 public:
    /**
     * @brief Construct a new Snake object.
     *
     * Initializes the snake at the center of a 10x10 map.
     */
    Snake();

    /**
     * @brief Move the snake in the specified direction.
     *
     * @param direction The direction to move ('U', 'D', 'L', 'R')
     */
    void Move(char direction);

    /**
     * @brief Grow the snake by adding a new segment at the tail.
     */
    void Grow();

    /**
     * @brief Get the current position of the snake.
     *
     * @return Vector of coordinate pairs representing snake segments
     */
    const std::vector<std::pair<int, int>>& GetPosition() const;

 private:
    std::vector<std::pair<int, int>> positions_;  ///< Current snake segment positions
    static constexpr int kDefaultX = 5;           ///< Default X coordinate
    static constexpr int kDefaultY = 5;           ///< Default Y coordinate
};

#endif  // INCLUDE_SNAKE_H_