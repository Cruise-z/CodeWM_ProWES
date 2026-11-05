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

class Map;

/**
 * @brief Represents the food item in the game.
 * 
 * The Food class manages the food's position and provides methods to
 * generate new food items and consume them. It ensures that food is
 * placed within the game boundaries.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a default position (invalid position).
   */
  Food();

  /**
   * @brief Generates a new food item at a random valid position.
   * 
   * This method places the food at a random location on the map that
   * does not overlap with the snake's body.
   * 
   * @param map Reference to the game map to determine valid positions
   */
  void generate(const Map& map);

  /**
   * @brief Consumes the current food item.
   * 
   * Marks the food as consumed, typically by setting its position to
   * an invalid state. After consumption, generate() should be called
   * to place new food.
   */
  void consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return A pair representing the x and y coordinates of the food
   */
  const std::pair<int, int>& getPosition() const;

  /**
   * @brief Checks if the food is currently active/valid.
   * 
   * @return true if the food is active and can be consumed, false otherwise
   */
  bool isValid() const;

 private:
  // Position of the food item
  std::pair<int, int> position_;
  
  // Flag indicating whether the food is currently valid/active
  bool is_valid_;
};

#endif  // INCLUDE_FOOD_H_