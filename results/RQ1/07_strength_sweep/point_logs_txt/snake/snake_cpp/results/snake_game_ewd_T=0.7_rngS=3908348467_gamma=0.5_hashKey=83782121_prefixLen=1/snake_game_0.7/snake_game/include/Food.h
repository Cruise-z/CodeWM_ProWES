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

#include <vector>
#include "Map.h"

/**
 * @brief Represents the food item in the game.
 * 
 * The Food class manages the generation and consumption of food items.
 * It provides methods for generating new food at random positions and
 * handling the consumption of food by the snake.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a default position or generates the first piece
   * of food on the game map.
   */
  Food();

  /**
   * @brief Generates a new food item at a random valid position.
   * 
   * Places the food at a location that is not occupied by the snake's body.
   * 
   * @param map Reference to the game map to determine valid positions.
   * @param snake Reference to the snake to avoid placing food on top of it.
   */
  void Generate(const Map& map, const Snake& snake);

  /**
   * @brief Handles the consumption of food by the snake.
   * 
   * Marks the food as consumed and prepares for generating new food.
   * This method is typically called when the snake's head occupies the same
   * position as the food.
   */
  void Consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return std::vector<int> The x,y coordinates of the food item.
   */
  std::vector<int> GetPosition() const;

  /**
   * @brief Checks if food is currently available (not consumed).
   * 
   * @return bool True if food exists and hasn't been consumed, false otherwise.
   */
  bool IsAvailable() const;

 private:
  // Position of the food item as [x, y] coordinates
  std::vector<int> position_;
  
  // Flag indicating whether food is currently available
  bool available_;
};

#endif  // INCLUDE_FOOD_H_