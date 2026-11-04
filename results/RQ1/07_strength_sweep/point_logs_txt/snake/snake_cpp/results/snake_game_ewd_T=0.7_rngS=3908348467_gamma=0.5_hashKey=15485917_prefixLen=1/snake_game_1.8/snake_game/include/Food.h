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
#include "Map.h"

/**
 * @brief Represents the food item in the snake game.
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
   * Initializes the food with a default position (invalid until generated).
   */
  Food();

  /**
   * @brief Generates food at a random valid position on the map.
   * 
   * This method places the food at a random position that is not occupied
   * by the snake's body. It ensures that the generated position is within
   * the bounds of the map and does not collide with the snake.
   * 
   * @param map The game map on which to generate the food
   */
  void generate(const Map& map);

  /**
   * @brief Consumes the food, removing it from the game.
   * 
   * This method is called when the snake eats the food. It marks the food
   * as consumed and prepares it for removal from the game state.
   */
  void consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return A pair representing the x and y coordinates of the food
   */
  const std::pair<int, int>& getPosition() const;

  /**
   * @brief Checks if the food is currently active (not consumed).
   * 
   * @return true if the food is active, false otherwise
   */
  bool isActive() const;

 private:
  // Position of the food on the map
  std::pair<int, int> position_;
  
  // Flag indicating whether the food is currently active
  bool is_active_;
};

#endif  // INCLUDE_FOOD_H_