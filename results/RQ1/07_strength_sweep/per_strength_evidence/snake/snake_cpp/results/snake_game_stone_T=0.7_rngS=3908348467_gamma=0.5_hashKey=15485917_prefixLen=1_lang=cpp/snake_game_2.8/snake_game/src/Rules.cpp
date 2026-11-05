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
}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * @param snake The snake to check for collisions.
 * @param map The game map to check against.
 * @return True if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake head position
  auto head = snake.GetHead();
  
  // Check if head is outside map boundaries
  if (!map.IsValidPosition(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  const auto& segments = snake.GetSegments();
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
 * @param snake The snake to check.
 * @param food The food to check against.
 * @return True if food was consumed, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Only check if food is active
  if (!food.IsActive()) {
    return false;
  }
  
  // Check if snake head is at the same position as food
  return snake.GetHead() == food.GetPosition();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method determines whether the game should continue or end
 * based on collision and food consumption events.
 * 
 * @param snake The snake in the game.
 * @param food The food in the game.
 * @param map The game map.
 * @param is_game_over Reference to a boolean indicating game over state.
 * @return True if the game state was updated, false otherwise.
 */
bool Rules::UpdateGameState(const Snake& snake, 
                            const Food& food, 
                            const Map& map, 
                            bool& is_game_over) const {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    is_game_over = true;
    return true;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    is_game_over = false;
    return true;
  }
  
  // No state change
  return false;
}