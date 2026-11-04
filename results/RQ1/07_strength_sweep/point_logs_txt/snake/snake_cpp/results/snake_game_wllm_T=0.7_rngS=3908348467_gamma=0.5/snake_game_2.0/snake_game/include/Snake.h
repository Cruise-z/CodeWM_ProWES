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
 * @brief Enumeration of possible directions for snake movement.
 */
enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

/**
 * @brief Represents a point in 2D space.
 */
struct Point {
    int x;
    int y;
    
    /**
     * @brief Default constructor initializes point to (0, 0).
     */
    Point() : x(0), y(0) {}
    
    /**
     * @brief Constructor with explicit coordinates.
     * 
     * @param x X coordinate
     * @param y Y coordinate
     */
    Point(int x, int y) : x(x), y(y) {}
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
     * Initializes the snake with a starting position.
     * 
     * @param initial_position The initial position of the snake's head.
     */
    explicit Snake(const Point& initial_position = Point(0, 0));

    /**
     * @brief Moves the snake in the specified direction.
     * 
     * Updates the snake's position based on the given direction.
     * 
     * @param direction The direction to move the snake.
     */
    void Move(Direction direction);

    /**
     * @brief Grows the snake by adding a new segment.
     * 
     * Adds a new segment to the end of the snake, effectively increasing
     * its length.
     */
    void Grow();

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * @return The current position of the snake's head.
     */
    Point GetPosition() const;

    /**
     * @brief Gets the current length of the snake.
     * 
     * @return The number of segments in the snake.
     */
    size_t GetLength() const;

private:
    // Snake body segments (head is at index 0)
    std::vector<Point> segments_;
    
    // Current direction of movement
    Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_