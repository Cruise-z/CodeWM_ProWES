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
 * @brief Food class represents the food item in the game.
 *
 * This class manages the food's position and provides methods for
 * generating and consuming the food.
 */
class Food {
 public:
  /**
   * @brief Construct a new Food object.
   *
   * Initializes the food with a default invalid position.
   */
  Food();

  /**
   * @brief Get the current position of the food.
   *
   * @return std::pair<int, int> The x and y coordinates of the food.
   */
  std::pair<int, int> GetPosition() const;

  /**
   * @brief Generate new food at a random valid position.
   *
   * @param max_x Maximum x coordinate for food placement.
   * @param max_y Maximum y coordinate for food placement.
   */
  void Generate(int max_x, int max_y);

  /**
   * @brief Consume the food.
   *
   * Marks the food as consumed by setting its position to invalid.
   */
  void Consume();

 private:
  /// The position of the food
  std::pair<int, int> position_;
};

#endif  // INCLUDE_FOOD_H_