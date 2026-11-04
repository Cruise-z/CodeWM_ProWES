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
 * @brief Represents a point in 2D space.
 */
struct Point {
    int32_t x;
    int32_t y;
    
    /**
     * @brief Default constructor.
     */
    Point() : x(0), y(0) {}
    
    /**
     * @brief Constructor with explicit coordinates.
     * 
     * @param x X coordinate
     * @param y Y coordinate
     */
    Point(int32_t x, int32_t y) : x(x), y(y) {}
};

/**
 * @brief Direction of snake movement.
 */
enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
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
     * @param initial_position Initial position of the snake's head
     */
    explicit Snake(const Point& initial_position);

    /**
     * @brief Moves the snake in the specified direction.
     * 
     * Updates the snake's position by moving its head one step in the given
     * direction. The body follows the head's movement.
     * 
     * @param direction Direction to move the snake
     */
    void move(Direction direction);

    /**
     * @brief Makes the snake grow by adding a new segment.
     * 
     * Adds a new segment to the snake's body at the tail position.
     * This is typically called when the snake consumes food.
     */
    void grow();

    /**
     * @brief Gets the current positions of all segments of the snake.
     * 
     * @return Vector of points representing each segment's position
     */
    const std::vector<Point>& get_position() const;

private:
    /// Current positions of all snake segments
    std::vector<Point> segments_;
    
    /// Current direction of snake movement
    Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_