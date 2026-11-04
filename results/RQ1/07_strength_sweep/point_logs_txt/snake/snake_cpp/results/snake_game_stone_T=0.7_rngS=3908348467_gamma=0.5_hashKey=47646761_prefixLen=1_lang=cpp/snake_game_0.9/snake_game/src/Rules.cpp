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

#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <algorithm>

/**
 * @brief Constructs a new Rules instance.
 */
Rules::Rules() {
  // No initialization required for current implementation
}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * @param snake The snake to check for collisions.
 * @param map The game map to check against.
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Point head = snake.GetHeadPosition();
  
  // Check if head is outside map boundaries
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  auto segments = snake.GetSegments();
  // Start from index 1 to skip the head
  for (size_t i = 1; i < segments.size(); ++i) {
    if (segments[i] == head) {
      return true;
    }
  }
  
  return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * @param snake The snake to check for food consumption.
 * @param food The food item to check against.
 * @return true if the snake's head is at the same position as the food, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If there's no food, return false
  if (food.IsEaten()) {
    return false;
  }
  
  // Get the snake's head position
  Point head = snake.GetHeadPosition();
  
  // Get the food position
  Point food_pos = food.GetPosition();
  
  // Check if head and food are at the same position
  return head == food_pos;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method determines whether the game should continue or end based on
 * collision detection and other game rules.
 * 
 * @param snake The current snake state.
 * @param food The current food state.
 * @param map The game map.
 * @param game_over Reference to a boolean that will be set to true if the game should end.
 * @return true if the game state was updated, false otherwise.
 */
bool Rules::UpdateGameState(const Snake& snake, const Food& food, const Map& map, bool& game_over) const {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    game_over = true;
    return true;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Food consumption handled elsewhere in the game loop
    return true;
  }
  
  // No state change
  return false;
}