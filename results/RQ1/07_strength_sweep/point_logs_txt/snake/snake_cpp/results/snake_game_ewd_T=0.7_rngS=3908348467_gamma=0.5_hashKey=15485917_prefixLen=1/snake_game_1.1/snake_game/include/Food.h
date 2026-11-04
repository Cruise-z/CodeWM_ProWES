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

#include "Map.h"

/**
 * @brief Represents a food item in the Snake game.
 * 
 * The food can be generated at a specific position and consumed by the snake.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food as inactive (not generated).
   */
  Food();

  /**
   * @brief Generates food at the specified position.
   * 
   * @param position The position where the food should be generated
   */
  void generate(const Position& position);

  /**
   * @brief Consumes the food, making it inactive.
   * 
   * This method should be called when the snake eats the food.
   */
  void consume();

  /**
   * @brief Checks if the food is currently active (generated and not consumed).
   * 
   * @return true if the food is active, false otherwise
   */
  bool is_active() const;

  /**
   * @brief Gets the current position of the food.
   * 
   * @return The position of the food, or an invalid position if not active
   */
  Position get_position() const;

 private:
  /** @brief The position of the food on the game map */
  Position position_;
  
  /** @brief Flag indicating whether the food is currently active */
  bool active_;
};

#endif  // INCLUDE_FOOD_H_