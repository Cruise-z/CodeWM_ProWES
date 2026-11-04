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
#include <cstdint>

/**
 * @brief Direction enumeration for snake movement.
 */
enum class Direction : std::int8_t {
    UP = 0,
    DOWN = 1,
    LEFT = 2,
    RIGHT = 3
};

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, length, and movement logic.
 * It provides methods for moving the snake and growing its body when it eats food.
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
    explicit Snake(const std::vector<std::int32_t>& start_position);

    /**
     * @brief Moves the snake in the specified direction.
     * 
     * Updates the snake's position based on the current direction.
     * The snake's body follows the head's movement.
     * 
     * @param direction The direction to move the snake
     */
    void move(Direction direction);

    /**
     * @brief Grows the snake by adding a new segment.
     * 
     * Increases the snake's length by one segment. This method is typically
     * called when the snake consumes food.
     */
    void grow();

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * @return A vector containing the x and y coordinates of the snake's head
     */
    const std::vector<std::int32_t>& get_position() const;

    /**
     * @brief Gets the current length of the snake.
     * 
     * @return The number of segments in the snake
     */
    std::size_t get_length() const;

private:
    /// The snake's body segments, where the first element is the head
    std::vector<std::vector<std::int32_t>> body_;
    
    /// Current direction of the snake's movement
    Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_