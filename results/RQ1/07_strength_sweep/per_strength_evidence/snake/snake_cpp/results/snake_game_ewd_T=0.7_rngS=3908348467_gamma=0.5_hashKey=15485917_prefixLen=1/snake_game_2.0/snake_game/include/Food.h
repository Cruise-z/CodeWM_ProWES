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
 * @brief Represents the food item in the Snake game.
 * 
 * The Food class manages the position of the food item on the game map.
 * It provides functionality to generate food at random positions and
 * to consume food when the snake interacts with it.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a default position (0, 0).
   */
  Food();

  /**
   * @brief Generates food at a random position within the given bounds.
   * 
   * @param width The maximum x-coordinate for food placement
   * @param height The maximum y-coordinate for food placement
   */
  void generate(int width, int height);

  /**
   * @brief Consumes the food, moving it to a new random position.
   * 
   * This method is called when the snake eats the food, causing the food
   * to be removed and generated at a new location.
   */
  void consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return std::pair<int, int> The x and y coordinates of the food
   */
  std::pair<int, int> getPosition() const;

 private:
  // Position of the food on the game map
  std::pair<int, int> position_;
};

#endif  // INCLUDE_FOOD_H_