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
 * @brief Direction of snake movement
 */
enum class Direction : std::int8_t {
    UP = 0,
    DOWN = 1,
    LEFT = 2,
    RIGHT = 3
};

/**
 * @brief Represents a point in 2D space
 */
struct Point {
    std::int32_t x;
    std::int32_t y;

    bool operator==(const Point& other) const {
        return x == other.x && y == other.y;
    }
};

/**
 * @brief Snake entity in the game
 * 
 * Manages the snake's body segments, movement, and growth logic.
 */
class Snake {
 public:
    /**
     * @brief Constructs a new Snake instance.
     * 
     * @param initial_position Starting position of the snake's head
     */
    explicit Snake(const Point& initial_position);

    /**
     * @brief Moves the snake one step in the current direction.
     * 
     * Updates the snake's body positions by shifting each segment forward
     * and adding a new head segment at the front.
     * 
     * @param direction Direction to move the snake
     */
    void move(Direction direction);

    /**
     * @brief Grows the snake by adding a new segment at the tail.
     * 
     * This method is typically called when the snake consumes food.
     */
    void grow();

    /**
     * @brief Gets the current body segments of the snake.
     * 
     * @return const std::vector<Point>& Reference to the snake's body segments
     */
    const std::vector<Point>& getBody() const;

    /**
     * @brief Checks if the snake's head collides with its own body.
     * 
     * @return true if collision detected, false otherwise
     */
    bool checkSelfCollision() const;

 private:
    std::vector<Point> body_;      ///< Body segments of the snake (head is at index 0)
    Direction current_direction_;  ///< Current movement direction of the snake
};

#endif  // INCLUDE_SNAKE_H_