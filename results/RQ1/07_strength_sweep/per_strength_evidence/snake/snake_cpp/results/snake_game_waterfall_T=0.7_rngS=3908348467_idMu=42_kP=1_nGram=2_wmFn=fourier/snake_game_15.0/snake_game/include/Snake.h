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
 * @brief Represents a 2D coordinate point.
 */
struct Point {
    std::int32_t x;
    std::int32_t y;
    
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
    Point(std::int32_t x, std::int32_t y) : x(x), y(y) {}
};

/**
 * @brief Snake entity managing movement and growth.
 *
 * This class encapsulates the snake's behavior including:
 * - Movement in four directions (up, down, left, right)
 * - Growth when consuming food
 * - Head position tracking
 */
class Snake {
 public:
    /**
     * @brief Constructs a new Snake instance with an initial position.
     * 
     * @param initial_position The starting position of the snake's head
     */
    explicit Snake(const Point& initial_position);

    /**
     * @brief Moves the snake in the specified direction.
     * 
     * @param direction The direction to move (up, down, left, right)
     */
    void Move(const Point& direction);

    /**
     * @brief Makes the snake grow by adding a new segment at the tail.
     */
    void Grow();

    /**
     * @brief Gets the current head position of the snake.
     * 
     * @return The head position as a Point
     */
    const Point& GetHead() const;

    /**
     * @brief Gets the current body segments of the snake.
     * 
     * @return Vector of Points representing snake body segments
     */
    const std::vector<Point>& GetBody() const;

 private:
    std::vector<Point> body_;  ///< Snake body segments, head is at index 0
};

#endif  // INCLUDE_SNAKE_H_