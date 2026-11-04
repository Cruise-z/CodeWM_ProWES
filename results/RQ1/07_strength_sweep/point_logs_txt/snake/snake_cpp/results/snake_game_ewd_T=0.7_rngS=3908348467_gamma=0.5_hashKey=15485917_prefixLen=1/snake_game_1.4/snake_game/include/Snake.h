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
 * The Snake class manages the snake's position, length, and movement behavior.
 * It provides methods for moving the snake and growing its body when it consumes food.
 */
class Snake {
 public:
    /// @brief Type alias for a coordinate pair (x, y)
    using Position = std::pair<int, int>;

    /**
     * @brief Constructs a new Snake instance.
     * 
     * Initializes the snake with a default starting position and length.
     * The snake starts with a single segment at position (0, 0).
     */
    Snake();

    /**
     * @brief Moves the snake one step in the current direction.
     * 
     * Updates the snake's position based on its current direction.
     * The head moves forward while the tail follows.
     */
    void move();

    /**
     * @brief Increases the length of the snake by one segment.
     * 
     * This method should be called when the snake consumes food.
     * The snake's body grows by adding a new segment at the tail.
     */
    void grow();

    /**
     * @brief Gets the current length of the snake.
     * 
     * @return size_t The number of segments in the snake's body
     */
    size_t getLength() const;

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * @return Position The (x, y) coordinates of the snake's head
     */
    Position getPosition() const;

    /**
     * @brief Sets the position of the snake's head.
     * 
     * @param position The new (x, y) coordinates for the snake's head
     */
    void setPosition(const Position& position);

 private:
    /// @brief The snake's body segments represented as positions
    std::vector<Position> body_;

    /// @brief The current direction of the snake's movement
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