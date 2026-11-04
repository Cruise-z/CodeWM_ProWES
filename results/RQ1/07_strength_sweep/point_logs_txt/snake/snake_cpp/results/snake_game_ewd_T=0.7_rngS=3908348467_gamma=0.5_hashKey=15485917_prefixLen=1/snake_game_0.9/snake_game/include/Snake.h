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
 * @brief Represents the snake entity in the game
 * 
 * The Snake class manages the snake's position, direction, and growth behavior.
 * It provides methods for moving the snake and growing its body.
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
   * The body segments follow the head in the movement sequence.
   */
  void move();

  /**
   * @brief Grows the snake by adding a new segment at the tail.
   * 
   * This method is typically called when the snake consumes food.
   */
  void grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return Point representing the head position
   */
  Point getPosition() const;

  /**
   * @brief Sets the snake's current direction.
   * 
   * @param direction New direction for the snake
   */
  void setDirection(Direction direction);

  /**
   * @brief Gets the current direction of the snake.
   * 
   * @return Direction enum representing the current direction
   */
  Direction getDirection() const;

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return Size_t representing the number of segments in the snake
   */
  size_t getLength() const;

 private:
  /// @brief The current direction of the snake
  Direction direction_;
  
  /// @brief The body segments of the snake
  std::vector<Point> body_;
  
  /// @brief The initial size of the snake
  static constexpr size_t kInitialLength = 3;
};

#endif  // INCLUDE_SNAKE_H_