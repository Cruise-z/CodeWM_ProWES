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
 * @brief Direction enumeration for snake movement.
 */
enum class Direction : uint8_t {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

/**
 * @brief Represents a 2D point with integer coordinates.
 */
struct Point {
    int32_t x;
    int32_t y;
    
    /**
     * @brief Constructor for Point.
     * 
     * @param x X coordinate
     * @param y Y coordinate
     */
    Point(int32_t x, int32_t y) : x(x), y(y) {}
};

/**
 * @brief Snake entity class.
 * 
 * This class represents the snake in the game, managing its position,
 * movement, and growth behavior.
 */
class Snake {
public:
    /**
     * @brief Constructs a new Snake instance.
     * 
     * Initializes the snake with a starting position.
     * 
     * @param start_position The initial position of the snake's head
     */
    explicit Snake(const Point& start_position);

    /**
     * @brief Moves the snake in the specified direction.
     * 
     * Updates the snake's head position based on the given direction.
     * The body follows the head's movement.
     * 
     * @param direction The direction to move the snake
     */
    void Move(Direction direction);

    /**
     * @brief Makes the snake grow by one segment.
     * 
     * Increases the snake's length by adding a new segment at the tail.
     */
    void Grow();

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * @return Point representing the head position
     */
    Point GetPosition() const;

    /**
     * @brief Sets the position of the snake's head.
     * 
     * @param position New head position
     */
    void SetPosition(const Point& position);

    /**
     * @brief Gets the current length of the snake.
     * 
     * @return uint32_t The number of segments in the snake
     */
    uint32_t GetLength() const;

private:
    /** @brief The snake's body segments */
    std::vector<Point> body_;
    
    /** @brief Current direction of movement */
    Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_