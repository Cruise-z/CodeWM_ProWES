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
 * @brief Direction of snake movement.
 */
enum class Direction : int8_t {
    UP = 0,
    DOWN = 1,
    LEFT = 2,
    RIGHT = 3
};

/**
 * @brief Represents a point on the game grid.
 */
struct Position {
    int16_t x;
    int16_t y;
    
    bool operator==(const Position& other) const {
        return x == other.x && y == other.y;
    }
};

/**
 * @brief Represents the snake entity in the game.
 * 
 * Manages the snake's position, direction, and growth mechanics.
 */
class Snake {
 public:
    /**
     * @brief Constructs a new Snake instance with default parameters.
     * 
     * Initializes the snake with a starting position at (0, 0),
     * direction set to UP, and length of 1.
     */
    Snake();

    /**
     * @brief Moves the snake one step in its current direction.
     * 
     * Updates the snake's head position based on its current direction.
     * The body segments follow the head.
     */
    void move();

    /**
     * @brief Increases the snake's length by one segment.
     * 
     * Called when the snake consumes food. Adds a new segment
     * at the tail of the snake.
     */
    void grow();

    /**
     * @brief Sets the direction of the snake.
     * 
     * @param direction New direction for the snake
     */
    void set_direction(Direction direction);

    /**
     * @brief Gets the current direction of the snake.
     * 
     * @return Current direction of the snake
     */
    Direction get_direction() const;

    /**
     * @brief Sets the position of the snake's head.
     * 
     * @param position New head position
     */
    void set_position(Position position);

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * @return Current head position
     */
    Position get_position() const;

    /**
     * @brief Gets the current length of the snake.
     * 
     * @return Length of the snake
     */
    uint16_t get_length() const;

 private:
    // Snake properties
    Position head_;
    Direction direction_;
    std::vector<Position> body_;
    uint16_t length_;
};

#endif  // INCLUDE_SNAKE_H_