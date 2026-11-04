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
 * The Food class manages the food's position and provides functionality
 * for generating new food items and consuming them. It ensures that food
 * appears at valid locations on the game map.
 */
class Food {
 public:
  // Type alias for position coordinates
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food at a default position. The actual position
   * should be set by calling Generate() or SetPosition().
   */
  Food();

  /**
   * @brief Generates a new food item at a random valid position.
   * 
   * Places the food at a location that is not occupied by the snake.
   * This method should be called when the snake consumes food or when
   * initializing the game.
   */
  void Generate();

  /**
   * @brief Consumes the food item.
   * 
   * Marks the food as consumed. Typically called when the snake moves
   * onto the food's position. After consumption, Generate() should be
   * called to place new food.
   */
  void Consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return Position The coordinates where the food is currently located
   */
  Position GetPosition() const;

  /**
   * @brief Sets the food's position explicitly.
   * 
   * @param position The new position for the food
   */
  void SetPosition(const Position& position);

 private:
  // Position of the food on the game map
  Position position_;
  
  // Flag indicating whether food is currently active/visible
  bool is_active_;
};

#endif  // INCLUDE_FOOD_H_