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
#include "Map.h"

/**
 * @brief Represents a position in the game grid.
 */
struct Position {
    int x;
    int y;
    
    /**
     * @brief Compares two positions for equality.
     */
    bool operator==(const Position& other) const {
        return x == other.x && y == other.y;
    }
};

/**
 * @brief Snake entity class.
 * 
 * This class manages the snake's movement, growth, and position tracking.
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
     * @brief Moves the snake one step in its current direction.
     * 
     * Updates the snake's head position based on its current direction.
     * The tail position is removed to maintain the snake's length.
     */
    void move();

    /**
     * @brief Increases the snake's length by one segment.
     * 
     * Adds a new segment to the snake's body at the tail position.
     */
    void grow();

    /**
     * @brief Gets the current length of the snake.
     * 
     * @return The number of segments in the snake.
     */
    size_t get_length() const;

    /**
     * @brief Gets the position of the snake's head.
     * 
     * @return The Position of the snake's head segment.
     */
    Position get_head_position() const;

    /**
     * @brief Gets the positions of all snake segments.
     * 
     * @return A vector containing the positions of all snake segments.
     */
    std::vector<Position> get_body_positions() const;

 private:
    // Snake body segments stored as positions
    std::vector<Position> body_;
    
    // Current direction of movement (0: up, 1: right, 2: down, 3: left)
    int direction_;
    
    // Default starting position
    static const Position kDefaultStartPos;
    
    // Default starting length
    static const size_t kDefaultLength;
};

#endif  // INCLUDE_SNAKE_H_