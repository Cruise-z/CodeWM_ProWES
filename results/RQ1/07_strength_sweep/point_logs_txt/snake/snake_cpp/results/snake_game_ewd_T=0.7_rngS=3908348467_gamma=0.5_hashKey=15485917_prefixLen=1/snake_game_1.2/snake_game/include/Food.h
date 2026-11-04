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
 * The Food class handles the generation, positioning, and consumption of food items.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food as not generated.
   */
  Food();

  /**
   * @brief Generates food at the specified position.
   * 
   * Sets the food's position and marks it as generated.
   * 
   * @param x The x-coordinate where the food should be generated
   * @param y The y-coordinate where the food should be generated
   */
  void Generate(int x, int y);

  /**
   * @brief Consumes the food.
   * 
   * Marks the food as consumed (not generated).
   */
  void Consume();

  /**
   * @brief Checks if the food has been generated.
   * 
   * @return true if the food is currently generated, false otherwise
   */
  bool IsGenerated() const;

  /**
   * @brief Gets the current position of the food.
   * 
   * @return A pair representing the (x, y) coordinates of the food
   */
  std::pair<int, int> GetPosition() const;

 private:
  std::pair<int, int> position_;  ///< The position of the food item
  bool is_generated_;             ///< Flag indicating whether food is currently generated
};

#endif  // INCLUDE_FOOD_H_