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
 * @brief Direction enumeration for snake movement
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
struct Point {
    int x;
    int y;
    
    // Default constructor
    Point() : x(0), y(0) {}
    
    // Parameterized constructor
    Point(int x_val, int y_val) : x(x_val), y(y_val) {}
};

/**
 * @brief Snake entity in the game
 * 
 * This class represents the snake in the snake game, handling its position,
 * movement, and growth logic.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance.
   * 
   * Initializes the snake at the default starting position (0, 0).
   */
  Snake();

  /**
   * @brief Moves the snake in the specified direction.
   * 
   * Updates the snake's position based on the given direction.
   * 
   * @param direction The direction to move the snake
   */
  void Move(Direction direction);

  /**
   * @brief Grows the snake by one unit.
   * 
   * Increases the snake's length. This is typically called when the snake
   * consumes food.
   */
  void Grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return Point representing the snake's head position
   */
  Point GetPosition() const;

  /**
   * @brief Sets the snake's position.
   * 
   * @param position The new position for the snake's head
   */
  void SetPosition(const Point& position);

 private:
  /// @brief The current position of the snake's head
  Point position_;
  
  /// @brief The current length of the snake
  int length_;
};

#endif  // INCLUDE_SNAKE_H_