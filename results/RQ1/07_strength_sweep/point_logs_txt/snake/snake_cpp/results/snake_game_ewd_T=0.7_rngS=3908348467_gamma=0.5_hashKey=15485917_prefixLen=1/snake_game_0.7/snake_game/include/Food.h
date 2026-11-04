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

#ifndef INCLUDE_FOOD_H_
#define INCLUDE_FOOD_H_

#include <utility>

/**
 * @brief Represents the food item in the game.
 * 
 * The Food class manages the food's position and provides functionality
 * to generate food at random locations and consume it when the snake eats it.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a default position. The actual position
   * should be set by calling generate() or setPosition().
   */
  Food();

  /**
   * @brief Generates food at a random position within the game map.
   * 
   * This method sets the food's position to a random location that is
   * within the game map boundaries and not occupied by the snake.
   */
  void generate();

  /**
   * @brief Consumes the food, typically called when the snake eats it.
   * 
   * Marks the food as consumed. After consumption, the food should be
   * regenerated at a new position.
   */
  void consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return std::pair<int, int> The x and y coordinates of the food
   */
  std::pair<int, int> getPosition() const;

  /**
   * @brief Sets the food's position directly.
   * 
   * @param position The new position as (x, y) coordinates
   */
  void setPosition(std::pair<int, int> position);

 private:
  /// @brief The current position of the food as (x, y) coordinates
  std::pair<int, int> position_;
};

#endif  // INCLUDE_FOOD_H_