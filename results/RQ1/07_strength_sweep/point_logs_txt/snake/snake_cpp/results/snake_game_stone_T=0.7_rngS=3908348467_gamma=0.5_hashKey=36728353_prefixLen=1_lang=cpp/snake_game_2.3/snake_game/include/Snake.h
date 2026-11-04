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
 * @brief Represents a direction of movement for the snake.
 */
enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

/**
 * @brief Represents a position on the game map.
 */
struct Position {
    int x;
    int y;
    
    /**
     * @brief Compares two positions for equality.
     * 
     * @param other The other position to compare with
     * @return true if positions are equal, false otherwise
     */
    bool operator==(const Position& other) const {
        return x == other.x && y == other.y;
    }
};

/**
 * @brief Represents the snake entity in the game.
 * 
 * The snake is responsible for movement and growth logic within the game.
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
  explicit Snake(const Position& start_position);

  /**
   * @brief Moves the snake in the specified direction.
   * 
   * Updates the snake's position based on the current direction.
   * 
   * @param direction The direction to move the snake
   */
  void move(Direction direction);

  /**
   * @brief Grows the snake by adding a new segment at the tail.
   * 
   * This method is typically called when the snake consumes food.
   */
  void grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return The position of the snake's head
   */
  Position get_position() const;

  /**
   * @brief Gets the entire body of the snake.
   * 
   * @return A vector containing all positions occupied by the snake
   */
  std::vector<Position> get_body() const;

 private:
  /// The snake's body segments, with head at index 0
  std::vector<Position> body_;
  
  /// The current direction of movement
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_