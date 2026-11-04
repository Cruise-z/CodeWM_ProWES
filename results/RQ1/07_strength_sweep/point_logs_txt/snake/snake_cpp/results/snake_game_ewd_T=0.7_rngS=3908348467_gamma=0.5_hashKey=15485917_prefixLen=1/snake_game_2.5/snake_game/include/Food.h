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
 * @brief Represents the food item in the game.
 * 
 * The Food class manages the food's position and provides methods for
 * generating new food at random locations and consuming food when the
 * snake interacts with it.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a default invalid position.
   */
  Food();

  /**
   * @brief Generates food at a random valid position on the map.
   * 
   * This method places the food at a random location that is not occupied
   * by the snake's body.
   * 
   * @param map The game map on which to generate the food
   */
  void generate(const Map& map);

  /**
   * @brief Consumes the food if the snake is at the same position.
   * 
   * When called, this method checks if the snake's head is at the same
   * position as the food. If so, it removes the food from the game and
   * returns true. Otherwise, it returns false.
   * 
   * @param snake The snake that might consume the food
   * @return true if the food was consumed, false otherwise
   */
  bool consume(const Snake& snake);

  /**
   * @brief Gets the current position of the food.
   * 
   * @return The coordinates of the food as a pair (x, y)
   */
  std::pair<int, int> getPosition() const;

 private:
  /// @brief The current position of the food
  std::pair<int, int> position_;
};

#endif  // INCLUDE_FOOD_H_