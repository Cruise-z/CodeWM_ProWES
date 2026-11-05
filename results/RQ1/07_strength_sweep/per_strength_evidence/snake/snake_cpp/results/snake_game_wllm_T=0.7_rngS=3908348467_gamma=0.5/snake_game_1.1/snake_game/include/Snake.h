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
 * @brief Position structure representing a coordinate on the game grid.
 */
struct Position {
    int16_t x;
    int16_t y;
    
    /**
     * @brief Constructor for Position.
     * 
     * @param x X-coordinate
     * @param y Y-coordinate
     */
    Position(int16_t x, int16_t y) : x(x), y(y) {}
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
     * @param initial_length Initial length of the snake (default: 1)
     */
    explicit Snake(const Position& initial_position, uint16_t initial_length = 1);

    /**
     * @brief Moves the snake in the specified direction.
     * 
     * Updates the snake's head position based on the current direction.
     * 
     * @param direction Direction to move the snake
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
     * @return Position of the snake's head
     */
    Position GetPosition() const;

    /**
     * @brief Gets the current length of the snake.
     * 
     * @return Length of the snake
     */
    uint16_t GetLength() const;

    /**
     * @brief Checks if the snake has collided with itself.
     * 
     * @return True if the snake has collided with itself, false otherwise
     */
    bool HasCollidedWithSelf() const;

private:
    /// @brief The current position of the snake's head
    Position head_position_;
    
    /// @brief The current direction the snake is moving
    Direction current_direction_;
    
    /// @brief The length of the snake
    uint16_t length_;
    
    /// @brief Vector storing the positions of all segments of the snake
    std::vector<Position> body_positions_;
};

#endif  // INCLUDE_SNAKE_H_