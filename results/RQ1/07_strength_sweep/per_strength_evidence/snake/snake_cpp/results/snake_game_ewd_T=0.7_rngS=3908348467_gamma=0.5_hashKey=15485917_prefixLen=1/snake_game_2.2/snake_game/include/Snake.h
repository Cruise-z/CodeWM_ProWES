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
#include "Point.h"

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, growth, and movement logic.
 * It tracks the snake's body segments and provides methods for updating
 * its position and growing when it consumes food.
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
     * @brief Moves the snake one step in the current direction.
     * 
     * Updates the snake's position by adding a new head segment and removing
     * the tail segment, unless the snake is growing.
     */
    void Move();

    /**
     * @brief Makes the snake grow by adding a new segment.
     * 
     * This method should be called when the snake consumes food.
     * The new segment will be added at the tail position.
     */
    void Grow();

    /**
     * @brief Gets the current size of the snake.
     * 
     * @return The number of segments in the snake
     */
    size_t GetSize() const;

    /**
     * @brief Gets the position of the snake's head.
     * 
     * @return The coordinates of the snake's head segment
     */
    Point GetHead() const;

    /**
     * @brief Gets all segments of the snake.
     * 
     * @return A vector containing all the snake's body segments
     */
    std::vector<Point> GetSegments() const;

 private:
    /** @brief The body segments of the snake. */
    std::vector<Point> segments_;

    /** @brief The direction the snake is currently moving. */
    Point direction_;
};

#endif  // INCLUDE_SNAKE_H_