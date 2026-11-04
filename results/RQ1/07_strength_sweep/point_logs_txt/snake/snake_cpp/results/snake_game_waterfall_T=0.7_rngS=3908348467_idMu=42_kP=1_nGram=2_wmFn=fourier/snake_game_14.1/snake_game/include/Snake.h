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
enum class Direction : int8_t {
    UP = 0,
    DOWN = 1,
    LEFT = 2,
    RIGHT = 3
};

/**
 * @brief Represents a coordinate position on the game map.
 */
struct Position {
    int16_t x;
    int16_t y;
    
    /**
     * @brief Default constructor.
     */
    Position() : x(0), y(0) {}
    
    /**
     * @brief Constructor with explicit coordinates.
     * 
     * @param x X coordinate
     * @param y Y coordinate
     */
    Position(int16_t x, int16_t y) : x(x), y(y) {}
};

/**
 * @brief Snake entity class.
 *
 * Manages the snake's position, growth, and movement logic.
 */
class Snake {
 public:
    /**
     * @brief Constructs a new Snake instance.
     *
     * Initializes the snake with a default starting position and length.
     */
    Snake();

    /**
     * @brief Moves the snake in the specified direction.
     *
     * Updates the snake's position based on the given direction.
     * The body follows the head's movement.
     *
     * @param direction The direction to move the snake
     */
    void Move(Direction direction);

    /**
     * @brief Makes the snake grow by adding a new segment.
     *
     * Increases the snake's length by appending a new segment
     * at the tail position.
     */
    void Grow();

    /**
     * @brief Gets the current head position of the snake.
     *
     * @return The head position as a Position object
     */
    Position GetHeadPosition() const;

    /**
     * @brief Gets the current position of the snake's body segments.
     *
     * @return Vector containing all body segment positions
     */
    std::vector<Position> GetBodyPositions() const;

    /**
     * @brief Sets the snake's head position explicitly.
     *
     * @param position The new head position
     */
    void SetPosition(const Position& position);

 private:
    std::vector<Position> body_;  ///< Snake body segments
    Direction direction_;         ///< Current moving direction
};

#endif  // INCLUDE_SNAKE_H_