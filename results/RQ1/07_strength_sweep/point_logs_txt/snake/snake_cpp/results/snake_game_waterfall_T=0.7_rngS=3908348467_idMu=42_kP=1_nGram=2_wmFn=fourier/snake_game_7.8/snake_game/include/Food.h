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

/**
 * @brief Food class represents the food item in the game.
 *
 * This class manages the food's position and provides functionality
 * for generating new food items and consuming existing ones.
 */
class Food {
 public:
  /**
   * @brief Construct a new Food object.
   *
   * Initializes the food at a default position.
   */
  Food();

  /**
   * @brief Generate a new food item at a random location.
   *
   * Places the food at a new position within the game map boundaries.
   */
  void Generate();

  /**
   * @brief Consume the current food item.
   *
   * Marks the food as consumed, which typically triggers regeneration
   * of a new food item in the next game cycle.
   */
  void Consume();

 private:
  /// Flag indicating whether the food is currently active/visible
  bool is_active_;
};

#endif  // INCLUDE_FOOD_H_