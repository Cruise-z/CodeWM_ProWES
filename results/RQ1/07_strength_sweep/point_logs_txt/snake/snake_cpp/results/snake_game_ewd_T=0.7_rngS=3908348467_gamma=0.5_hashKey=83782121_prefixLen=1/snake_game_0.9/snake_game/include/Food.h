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

#include "Map.h"
#include <utility>

/**
 * @brief Represents the food item in the Snake game.
 * 
 * The Food class handles the generation and consumption of food items.
 * It provides methods to generate food at random locations on the map
 * and to consume food when the snake interacts with it.
 */
class Food {
 public:
  /// @brief Type alias for position coordinates
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a default position or prepares it for generation.
   */
  Food();

  /**
   * @brief Generates food at a random valid position on the map.
   * 
   * Places the food at a location that is not occupied by the snake.
   * The position is chosen randomly within the bounds of the map.
   * 
   * @param map Reference to the game map to determine valid positions
   */
  void Generate(const Map& map);

  /**
   * @brief Consumes the food, typically when the snake eats it.
   * 
   * This method is called when the snake's head occupies the same position
   * as the food. It marks the food as consumed and prepares it for regeneration.
   */
  void Consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return Position of the food on the game map
   */
  Position GetPosition() const;

  /**
   * @brief Checks if the food is currently consumed.
   * 
   * @return true if the food has been consumed, false otherwise
   */
  bool IsConsumed() const;

 private:
  /// @brief Current position of the food
  Position position_;
  
  /// @brief Flag indicating whether the food has been consumed
  bool consumed_;
};

#endif  // INCLUDE_FOOD_H_