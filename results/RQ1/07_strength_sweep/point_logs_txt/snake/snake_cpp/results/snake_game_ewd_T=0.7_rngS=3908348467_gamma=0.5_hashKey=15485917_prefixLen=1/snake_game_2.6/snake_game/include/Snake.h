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
#include <vector>

/**
 * @brief Enum representing the direction of snake movement.
 */
enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

/**
 * @brief Represents a 2D point in the game world.
 */
struct Point {
    int x;  ///< X coordinate
    int y;  ///< Y coordinate

    /**
     * @brief Constructor for Point.
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    Point(int x = 0, int y = 0) : x(x), y(y) {}
};

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, direction, and growth behavior.
 * It provides methods for moving the snake and growing its body when it consumes food.
 */
class Snake {
 public:
    /**
     * @brief Constructs a new Snake instance.
     * 
     * Initializes the snake with a default starting position and direction.
     */
    Snake();

    /**
     * @brief Moves the snake one step in its current direction.
     * 
     * Updates the snake's head position based on its current direction.
     * The rest of the body follows the head.
     */
    void move();

    /**
     * @brief Grows the snake by adding a new segment at the tail.
     * 
     * This method should be called when the snake consumes food.
     */
    void grow();

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * @return Point representing the head position
     */
    Point get_position() const;

    /**
     * @brief Gets the current direction of the snake.
     * 
     * @return Direction enum value representing the current direction
     */
    Direction get_direction() const;

    /**
     * @brief Sets the direction of the snake.
     * 
     * @param direction New direction for the snake
     */
    void set_direction(Direction direction);

    /**
     * @brief Sets the position of the snake's head.
     * 
     * @param position New head position
     */
    void set_position(Point position);

    /**
     * @brief Gets the current length of the snake.
     * 
     * @return int representing the number of segments in the snake
     */
    int get_length() const;

 private:
    Point head_;              ///< Current position of the snake's head
    Direction direction_;     ///< Current direction of movement
    std::vector<Point> body_; ///< Full body segments of the snake
    static constexpr int kDefaultLength = 1;  ///< Default initial length
};

#endif  // INCLUDE_SNAKE_H_