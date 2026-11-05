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
 * @brief Represents the food item in the game.
 * 
 * The Food class handles the generation and consumption of food items.
 * It provides methods to generate food at random locations on the game map
 * and to consume food when the snake collides with it.
 */
class Food {
 public:
  /// @brief Type alias for food position coordinates
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a default position or generates a new one.
   */
  Food();

  /**
   * @brief Generates a new food item at a random valid position on the map.
   * 
   * This method places the food at a location that is not occupied by the snake
   * or any other obstacles on the map.
   * 
   * @param map The game map used to determine valid positions
   */
  void Generate(const Map& map);

  /**
   * @brief Consumes the current food item.
   * 
   * This method marks the food as consumed and prepares it for regeneration.
   * It should be called when the snake collides with the food.
   */
  void Consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return Position The coordinates of the food item
   */
  Position GetPosition() const;

  /**
   * @brief Checks if the food is currently consumed.
   * 
   * @return bool True if the food has been consumed, false otherwise
   */
  bool IsConsumed() const;

 private:
  /// @brief The position of the food on the game map
  Position position_;
  
  /// @brief Flag indicating whether the food has been consumed
  bool consumed_;
  
  /// @brief Default position for food (invalid until generated)
  static const Position kInvalidPosition;
};

#endif  // INCLUDE_FOOD_H_