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
#include <random>

// Forward declaration to avoid circular dependency
class Map;

/**
 * @brief Represents the food item in the snake game.
 * 
 * The Food class manages the generation and consumption of food items
 * within the game map. It ensures that food appears at valid locations
 * that don't overlap with the snake's body.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a default position. The actual position
   * is set when Generate() is called for the first time.
   */
  Food();

  /**
   * @brief Generates a new food item at a random valid location.
   * 
   * Places the food at a position that is not occupied by the snake
   * or any other obstacles. The position is chosen randomly from
   * available locations on the game map.
   * 
   * @param map Reference to the game map to ensure valid placement.
   * @param snake Reference to the snake to avoid placing food on it.
   */
  void Generate(const Map& map, const Snake& snake);

  /**
   * @brief Consumes the current food item.
   * 
   * Marks the food as consumed and prepares for generating a new one.
   * This method should be called when the snake eats the food.
   */
  void Consume();

  /**
   * @brief Gets the current position of the food.
   * 
   * Returns the coordinates of the food item on the game map.
   * 
   * @return std::pair<int, int> Food position as (x, y) coordinates.
   */
  std::pair<int, int> GetPosition() const;

  /**
   * @brief Checks if food is currently active/visible.
   * 
   * Determines whether the food item has been consumed and needs regeneration.
   * 
   * @return true if food is active, false otherwise.
   */
  bool IsActive() const;

 private:
  // Position of the food item
  std::pair<int, int> position_;
  
  // Flag indicating if food is currently active
  bool is_active_;
  
  // Random number generator for food placement
  mutable std::mt19937 rng_;
  
  // Random device for seeding the generator
  std::random_device rd_;
};

#endif  // INCLUDE_FOOD_H_