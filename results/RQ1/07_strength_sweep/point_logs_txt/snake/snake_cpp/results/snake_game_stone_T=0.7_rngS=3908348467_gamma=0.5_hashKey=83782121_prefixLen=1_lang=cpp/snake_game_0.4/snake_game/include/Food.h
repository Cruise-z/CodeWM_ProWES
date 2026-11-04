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
#include <cstdint>

/**
 * @brief Represents the food entity in the game.
 * 
 * The Food class manages the food's position and provides methods
 * for generating new food and consuming existing food.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a default position.
   */
  Food();

  /**
   * @brief Generates new food at a random position.
   * 
   * Places the food at a new location within the game map boundaries.
   * The position is chosen randomly, avoiding occupied positions.
   */
  void Generate();

  /**
   * @brief Consumes the food.
   * 
   * Marks the food as consumed and prepares it for removal from the game.
   * This method is typically called when the snake eats the food.
   */
  void Consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return std::vector<int> The x,y coordinates of the food.
   */
  std::vector<int> GetPosition() const;

  /**
   * @brief Sets the position of the food.
   * 
   * @param position The new position as a vector of x,y coordinates.
   */
  void SetPosition(const std::vector<int>& position);

  /**
   * @brief Checks if the food has been consumed.
   * 
   * @return true if the food has been consumed, false otherwise.
   */
  bool IsConsumed() const;

 private:
  // Food properties
  std::vector<int> position_;  ///< Current position of the food
  bool consumed_;              ///< Flag indicating if the food has been consumed
  static constexpr int kDefaultX = 5;  ///< Default initial x position
  static constexpr int kDefaultY = 5;  ///< Default initial y position
};

#endif  // INCLUDE_FOOD_H_