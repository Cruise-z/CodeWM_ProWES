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

// Forward declaration to avoid circular dependency
class Map;

/**
 * @brief Represents food in the game.
 * 
 * This class handles the generation and consumption of food items
 * that the snake can eat to grow.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * @param position The initial position of the food item.
   */
  explicit Food(std::pair<int, int> position);

  /**
   * @brief Generates new food at a random position on the map.
   * 
   * This method places food at a location that doesn't collide with
   * the snake's current body positions.
   * 
   * @param map The game map to generate food on.
   * @param snake The snake to avoid when generating food.
   */
  void Generate(const Map& map, const Snake& snake);

  /**
   * @brief Consumes the food, removing it from the game.
   * 
   * This method is called when the snake moves onto the food's position.
   */
  void Consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * @return The coordinates of the food item.
   */
  std::pair<int, int> GetPosition() const;

  /**
   * @brief Checks if food is currently active (exists in the game).
   * 
   * @return True if food exists, false otherwise.
   */
  bool IsActive() const;

 private:
  // Position of the food item
  std::pair<int, int> position_;
  
  // Whether the food is currently active in the game
  bool is_active_;
};

#endif  // INCLUDE_FOOD_H_