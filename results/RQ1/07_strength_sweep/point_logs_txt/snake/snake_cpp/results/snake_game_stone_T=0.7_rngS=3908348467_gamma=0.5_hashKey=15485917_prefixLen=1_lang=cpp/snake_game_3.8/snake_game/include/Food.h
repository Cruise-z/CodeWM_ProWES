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
 * This class manages the food's position and provides functionality
 * for generating new food and consuming existing food.
 */
class Food {
 public:
  /// @brief Type alias for a position coordinate.
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Food instance.
   * 
   * @param position The initial position of the food.
   */
  explicit Food(const Position& position);

  /**
   * @brief Generates new food at a random position.
   * 
   * This method updates the food's position to a new random location.
   * The actual implementation of randomness is left to the caller or
   * Rules class.
   * 
   * @param new_position The new position for the food.
   */
  void Generate(const Position& new_position);

  /**
   * @brief Consumes the food.
   * 
   * This method marks the food as consumed. Typically, after consumption,
   * a new food item should be generated.
   */
  void Consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return Position The coordinates of the food.
   */
  Position GetPosition() const;

  /**
   * @brief Checks if the food is currently active (not consumed).
   * 
   * @return bool True if the food is active, false otherwise.
   */
  bool IsAlive() const;

 private:
  /// @brief The current position of the food.
  Position position_;

  /// @brief Flag indicating whether the food is currently active.
  bool is_alive_;
};

#endif  // INCLUDE_FOOD_H_