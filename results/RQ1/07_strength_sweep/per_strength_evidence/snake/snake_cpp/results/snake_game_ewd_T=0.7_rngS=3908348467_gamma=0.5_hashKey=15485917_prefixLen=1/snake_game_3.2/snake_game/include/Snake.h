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
 * @brief Enum representing the direction of snake movement
 */
enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

/**
 * @brief Represents a point in 2D space
 */
struct Position {
    int x;
    int y;
    
    /**
     * @brief Constructor for Position
     * @param x X coordinate
     * @param y Y coordinate
     */
    Position(int x, int y) : x(x), y(y) {}
    
    /**
     * @brief Default constructor for Position
     */
    Position() : x(0), y(0) {}
};

/**
 * @brief Represents the snake in the Snake game
 * 
 * This class manages the snake's position, movement, and growth.
 */
class Snake {
 public:
    /**
     * @brief Constructs a new Snake instance at the given position
     * @param initial_position The starting position of the snake
     */
    explicit Snake(const Position& initial_position);
    
    /**
     * @brief Moves the snake in the specified direction
     * @param direction The direction to move the snake
     */
    void move(Direction direction);
    
    /**
     * @brief Makes the snake grow by adding a new segment at the tail
     */
    void grow();
    
    /**
     * @brief Gets the current position of the snake's head
     * @return The position of the snake's head
     */
    Position getPosition() const;
    
    /**
     * @brief Gets the current length of the snake
     * @return The length of the snake
     */
    size_t getLength() const;

 private:
    /// @brief The current position of the snake's head
    Position head_position_;
    
    /// @brief The direction the snake is currently moving
    Direction current_direction_;
    
    /// @brief The length of the snake
    size_t length_;
};

#endif  // INCLUDE_SNAKE_H_