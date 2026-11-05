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
 * @brief Represents the food item in the Snake game.
 * 
 * The Food class manages the generation and consumption of food items.
 * It provides functionality to generate food at random positions on the map
 * and to handle the consumption of food by the snake.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a default position and state.
   */
  Food();

  /**
   * @brief Generates a new food item at a random position on the map.
   * 
   * This method places the food at a location that is not occupied by the snake.
   * 
   * @param map The game map used to determine valid positions for food generation.
   */
  void Generate(const Map& map);

  /**
   * @brief Handles the consumption of food by the snake.
   * 
   * This method marks the food as consumed and prepares it for regeneration.
   * It should be called when the snake's head occupies the same position as the food.
   */
  void Consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return std::vector<int> The x,y coordinates of the food item.
   */
  std::vector<int> GetPosition() const;

  /**
   * @brief Checks if the food is currently available for consumption.
   * 
   * @return bool True if the food is available, false if it has been consumed.
   */
  bool IsAvailable() const;

 private:
  // Position of the food item [x, y]
  std::vector<int> position_;
  
  // Flag indicating whether the food is currently available
  bool is_available_;
  
  // Default position for food (will be set during generation)
  static const std::vector<int> kDefaultPosition_;
};

#endif  // INCLUDE_FOOD_H_