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
 * The snake has a head position, body segments, and can move and grow.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance with default starting position.
   * 
   * Initializes the snake with a single segment at the center of a 20x20 map.
   */
  Snake();

  /**
   * @brief Constructs a new Snake instance with custom starting position.
   * 
   * @param start_position The initial position of the snake's head
   */
  explicit Snake(const Position& start_position);

  /**
   * @brief Moves the snake one step in its current direction.
   * 
   * Updates the snake's head position and shifts all body segments accordingly.
   */
  void move();

  /**
   * @brief Increases the length of the snake by one segment.
   * 
   * Adds a new segment at the tail of the snake.
   */
  void grow();

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return The number of segments in the snake
   */
  size_t get_length() const;

  /**
   * @brief Gets the position of the snake's head.
   * 
   * @return The head position of the snake
   */
  Position get_head_position() const;

  /**
   * @brief Sets the snake's head position.
   * 
   * @param position The new head position
   */
  void set_position(const Position& position);

 private:
  /** @brief The current head position of the snake */
  Position head_;
  
  /** @brief The body segments of the snake */
  std::vector<Position> body_;
  
  /** @brief The current direction the snake is moving */
  enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
  };
  
  /** @brief Current movement direction */
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_