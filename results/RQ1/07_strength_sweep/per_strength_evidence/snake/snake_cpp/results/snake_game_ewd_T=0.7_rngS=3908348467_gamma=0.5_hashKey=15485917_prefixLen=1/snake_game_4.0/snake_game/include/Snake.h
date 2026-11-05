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
 * @brief Direction enumeration for snake movement
 */
enum class Direction : std::int8_t {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

/**
 * @brief Represents a 2D point with integer coordinates
 */
struct Point {
    std::int32_t x;  ///< X coordinate
    std::int32_t y;  ///< Y coordinate

    /**
     * @brief Constructor for Point
     * @param x X coordinate
     * @param y Y coordinate
     */
    Point(std::int32_t x, std::int32_t y) : x(x), y(y) {}
};

/**
 * @brief Represents the Snake entity in the game
 * 
 * This class manages the snake's position, growth, and movement logic.
 */
class Snake {
 public:
    /**
     * @brief Constructs a new Snake instance with initial position
     * @param initial_position Starting position of the snake
     */
    explicit Snake(const Point& initial_position);

    /**
     * @brief Moves the snake in the specified direction
     * @param direction Direction to move the snake
     */
    void move(Direction direction);

    /**
     * @brief Grows the snake by adding a new segment at the tail
     */
    void grow();

    /**
     * @brief Gets the current position of the snake's head
     * @return Current head position
     */
    Point getPosition() const;

    /**
     * @brief Gets the current length of the snake
     * @return Length of the snake
     */
    std::size_t getLength() const;

 private:
    std::vector<Point> segments_;  ///< Vector storing all snake segments
    Direction current_direction_;  ///< Current movement direction of the snake
};

#endif  // INCLUDE_SNAKE_H_