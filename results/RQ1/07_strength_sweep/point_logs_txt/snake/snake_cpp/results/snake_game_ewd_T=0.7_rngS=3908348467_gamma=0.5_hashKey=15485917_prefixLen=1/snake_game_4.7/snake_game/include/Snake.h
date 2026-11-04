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
    UP,
    DOWN,
    LEFT,
    RIGHT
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
 * This class manages the snake's body segments, movement, and growth logic.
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
     * @brief Moves the snake one step in the current direction.
     * 
     * Updates the snake's body by adding a new head segment and removing the tail.
     * The snake's head moves according to its current direction.
     */
    void move();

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
     * @brief Gets the current head position of the snake.
     * 
     * @return Point The current head position
     */
    Point getHead() const;

    /**
     * @brief Sets the direction of the snake's movement.
     * 
     * @param direction New direction for the snake
     */
    void setDirection(Direction direction);

    /**
     * @brief Gets the current direction of the snake.
     * 
     * @return Direction Current movement direction
     */
    Direction getDirection() const;

 private:
    /// @brief The body segments of the snake, stored with head at index 0
    std::vector<Point> body_;
    
    /// @brief Current movement direction of the snake
    Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_