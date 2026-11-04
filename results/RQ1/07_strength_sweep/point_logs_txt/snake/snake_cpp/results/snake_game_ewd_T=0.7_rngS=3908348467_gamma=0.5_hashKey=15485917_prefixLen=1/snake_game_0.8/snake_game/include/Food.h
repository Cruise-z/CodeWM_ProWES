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

#include "Snake.h"
#include "Map.h"

/**
 * @brief Represents the food item in the game.
 * 
 * The Food class handles the generation and consumption of food items.
 * It provides functionality to generate food at random positions within the map
 * and to handle the consumption of food by the snake.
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
   * @brief Generates food at a random position on the map.
   * 
   * This method places the food at a random position that is not occupied
   * by the snake's body.
   */
  void generate();

  /**
   * @brief Consumes the food item.
   * 
   * This method marks the food as consumed and prepares it for regeneration.
   */
  void consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return Point representing the food position
   */
  Point getPosition() const;

  /**
   * @brief Sets the position of the food.
   * 
   * @param position New food position
   */
  void setPosition(const Point& position);

 private:
  /// @brief Current position of the food item.
  Point position_;
};

#endif  // INCLUDE_FOOD_H_