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

#include <utility>

/**
 * @brief Direction enum for snake movement
 */
enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

/**
 * @brief Represents a 2D point
 */
struct Point {
    int x;
    int y;
    
    Point(int x_val, int y_val) : x(x_val), y(y_val) {}
};

/**
 * @brief Represents the snake in the Snake game
 * 
 * This class manages the snake's position, growth, and movement.
 */
class Snake {
 public:
    /**
     * @brief Constructs a new Snake instance.
     * 
     * @param initial_position The starting position of the snake
     */
    explicit Snake(const Point& initial_position);

    /**
     * @brief Moves the snake in the specified direction.
     * 
     * @param direction The direction to move the snake
     */
    void move(Direction direction);

    /**
     * @brief Makes the snake grow by adding a new segment.
     * 
     * This method adds a new segment to the snake's body at its current head position.
     */
    void grow();

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * @return Point The current head position of the snake
     */
    Point getPosition() const;

 private:
    /// @brief The current position of the snake's head
    Point position_;
};

#endif  // INCLUDE_SNAKE_H_