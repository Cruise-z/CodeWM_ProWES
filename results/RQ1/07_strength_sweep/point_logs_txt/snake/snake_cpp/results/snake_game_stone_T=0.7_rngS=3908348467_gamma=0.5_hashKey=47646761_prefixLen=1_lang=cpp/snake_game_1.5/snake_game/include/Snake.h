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
 * @brief Direction enumeration for snake movement.
 */
enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

/**
 * @brief Position structure to represent coordinates.
 */
struct Position {
    int x;
    int y;
    
    /**
     * @brief Constructor for Position.
     * 
     * @param x X coordinate
     * @param y Y coordinate
     */
    Position(int x, int y) : x(x), y(y) {}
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
   * @param initial_position Starting position of the snake
   */
  explicit Snake(const Position& initial_position);

  /**
   * @brief Moves the snake in the specified direction.
   * 
   * @param direction Direction to move the snake
   */
  void move(Direction direction);

  /**
   * @brief Grows the snake by adding a new segment at the tail.
   */
  void grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return Position of the snake's head
   */
  Position getPosition() const;

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return Length of the snake
   */
  size_t getLength() const;

  /**
   * @brief Checks if the snake has collided with itself.
   * 
   * @return True if collision occurred, false otherwise
   */
  bool checkSelfCollision() const;

 private:
  // Snake body segments
  std::vector<Position> body_;
  
  // Current direction of movement
  Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_