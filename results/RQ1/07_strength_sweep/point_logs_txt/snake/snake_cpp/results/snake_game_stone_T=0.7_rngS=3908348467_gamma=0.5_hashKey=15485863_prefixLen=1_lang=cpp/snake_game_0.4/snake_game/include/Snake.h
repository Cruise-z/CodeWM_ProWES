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
    int16_t x;
    int16_t y;
    
    /**
     * @brief Constructor for Point.
     * @param x X coordinate
     * @param y Y coordinate
     */
    Point(int16_t x, int16_t y) : x(x), y(y) {}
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
     * @param start_position Initial position of the snake's head.
     */
    explicit Snake(const Point& start_position);

    /**
     * @brief Moves the snake in the specified direction.
     * 
     * Updates the snake's position by moving its head in the given direction.
     * The body follows the head's movement.
     * 
     * @param direction Direction to move the snake.
     */
    void move(Direction direction);

    /**
     * @brief Grows the snake by adding a new segment at the tail.
     * 
     * This method is called when the snake consumes food, extending its length.
     */
    void grow();

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * @return Point representing the head's position.
     */
    Point getPosition() const;

    /**
     * @brief Gets the current length of the snake.
     * 
     * @return uint16_t representing the number of segments in the snake.
     */
    uint16_t getLength() const;

    /**
     * @brief Gets the entire body of the snake.
     * 
     * @return std::vector<Point> containing all segments of the snake.
     */
    std::vector<Point> getBody() const;

private:
    /// The body of the snake, with head at index 0
    std::vector<Point> body_;
    
    /// Current direction of movement
    Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_