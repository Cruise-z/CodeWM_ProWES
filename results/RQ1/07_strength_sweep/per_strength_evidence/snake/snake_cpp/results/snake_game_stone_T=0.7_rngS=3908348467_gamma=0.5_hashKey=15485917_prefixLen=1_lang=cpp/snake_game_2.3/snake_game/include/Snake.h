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
 * @brief Represents a 2D point coordinate.
 */
struct Point {
    int32_t x;
    int32_t y;
    
    bool operator==(const Point& other) const {
        return x == other.x && y == other.y;
    }
};

/**
 * @brief Enumerates possible directions for snake movement.
 */
enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, growth, and movement logic.
 * It tracks the snake's body segments and provides methods for updating
 * its position and size.
 */
class Snake {
 public:
    /**
     * @brief Constructs a new Snake instance.
     * 
     * Initializes the snake with a starting position.
     * 
     * @param start_position The initial position of the snake's head.
     */
    explicit Snake(const Point& start_position);

    /**
     * @brief Moves the snake one step in the current direction.
     * 
     * Updates the snake's body positions by shifting them forward
     * and adding a new head position based on the current direction.
     */
    void move();

    /**
     * @brief Increases the length of the snake by one segment.
     * 
     * This method should be called when the snake consumes food.
     * The new segment is added to the tail of the snake.
     */
    void grow();

    /**
     * @brief Gets the current head position of the snake.
     * 
     * @return Point The coordinates of the snake's head.
     */
    Point get_head() const;

    /**
     * @brief Gets the current length of the snake.
     * 
     * @return size_t The number of segments in the snake.
     */
    size_t get_length() const;

    /**
     * @brief Gets the current body segments of the snake.
     * 
     * @return const std::vector<Point>& Reference to the vector of body segments.
     */
    const std::vector<Point>& get_body() const;

 private:
    /** @brief The body segments of the snake, ordered from head to tail. */
    std::vector<Point> body_;

    /** @brief The current direction of the snake's movement. */
    Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_