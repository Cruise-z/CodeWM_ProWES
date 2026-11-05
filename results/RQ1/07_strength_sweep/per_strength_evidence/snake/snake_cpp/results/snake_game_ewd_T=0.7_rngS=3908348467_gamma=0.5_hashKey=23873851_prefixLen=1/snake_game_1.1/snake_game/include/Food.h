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
#include <random>

/**
 * @brief Represents the food item in the Snake game.
 * 
 * The Food class manages the generation and consumption of food items.
 * It provides functionality to generate food at random positions on the game map
 * and to handle the consumption of food by the snake.
 */
class Food {
 public:
  /// @brief A coordinate pair representing a position on the game grid.
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a default position. The actual position
   * will be set by the Generate method.
   */
  Food();

  /**
   * @brief Generates a new food item at a random position.
   * 
   * Places the food at a random location on the game map that is not
   * currently occupied by the snake.
   * 
   * @param max_x Maximum x-coordinate for food placement.
   * @param max_y Maximum y-coordinate for food placement.
   * @param snake_positions Positions occupied by the snake.
   */
  void Generate(int max_x, int max_y, const std::vector<Position>& snake_positions);

  /**
   * @brief Consumes the current food item.
   * 
   * Marks the food as consumed. After consumption, the food should be regenerated
   * before the next use.
   */
  void Consume();

  /**
   * @brief Checks if food has been consumed.
   * 
   * @return true if the food has been consumed, false otherwise.
   */
  bool IsConsumed() const;

  /**
   * @brief Gets the current position of the food.
   * 
   * @return Position The coordinates of the food item.
   */
  Position GetPosition() const;

 private:
  /// @brief The position of the food on the game grid.
  Position position_;

  /// @brief Flag indicating whether the food has been consumed.
  bool consumed_;
  
  /// @brief Random number generator for food placement.
  std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_