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
 * This class manages the food's position and provides functionality
 * for generating new food and consuming existing food.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food at a random position on the game map.
   */
  Food();

  /**
   * @brief Generates new food at a random position.
   * 
   * This method places the food at a new random location on the game map,
   * ensuring it doesn't appear on top of the snake.
   */
  void generate();

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * @param snake_head_pos The current position of the snake's head.
   * @return true if the snake head is at the same position as the food, false otherwise.
   */
  bool is_consumed(const std::vector<std::int32_t>& snake_head_pos) const;

  /**
   * @brief Gets the current position of the food.
   * 
   * @return The position of the food as [x, y].
   */
  std::vector<std::int32_t> get_position() const;

 private:
  std::vector<std::int32_t> position_;  //!< The current position of the food
};

#endif  // INCLUDE_FOOD_H_