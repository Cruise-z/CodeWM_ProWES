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
 * @brief Direction enum for snake movement.
 */
enum class Direction : uint8_t {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

/**
 * @brief Represents a point in 2D space.
 */
struct Point {
    int16_t x;
    int16_t y;

    /**
     * @brief Constructor for Point.
     * 
     * @param x X coordinate
     * @param y Y coordinate
     */
    Point(int16_t x, int16_t y) : x(x), y(y) {}
};

/**
 * @brief Snake entity class.
 * 
 * This class represents the snake in the game, handling its movement,
 * growth, and position tracking.
 */
class Snake {
public:
    /**
     * @brief Constructs a new Snake instance.
     * 
     * @param start_position Initial position of the snake's head
     * @param initial_length Initial length of the snake (default: 3)
     */
    Snake(const Point& start_position, uint8_t initial_length = 3);

    /**
     * @brief Moves the snake in the specified direction.
     * 
     * @param direction Direction to move the snake
     */
    void Move(Direction direction);

    /**
     * @brief Makes the snake grow by one segment.
     * 
     * The snake grows by adding a new segment at its tail.
     */
    void Grow();

    /**
     * @brief Gets the current head position of the snake.
     * 
     * @return Point representing the head position
     */
    Point GetHead() const;

    /**
     * @brief Gets the current body segments of the snake.
     * 
     * @return Vector of Points representing the snake's body segments
     */
    std::vector<Point> GetBody() const;

    /**
     * @brief Checks if the snake has collided with itself.
     * 
     * @return true if collision detected, false otherwise
     */
    bool HasSelfCollision() const;

private:
    // Snake body segments (head is at index 0)
    std::vector<Point> body_;

    // Current movement direction
    Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_