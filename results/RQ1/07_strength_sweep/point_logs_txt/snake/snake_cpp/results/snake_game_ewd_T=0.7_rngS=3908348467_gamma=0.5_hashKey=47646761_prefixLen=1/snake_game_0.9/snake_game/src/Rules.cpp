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
#include <algorithm>

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules() {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * This method determines if the snake's head position is either outside
 * the map boundaries or overlapping with any of its body segments.
 * 
 * @param snake The current state of the snake.
 * @param map The game map with boundaries.
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check if snake head is within map bounds
  if (!map.IsWithinBounds(snake.GetHead())) {
    return true;
  }
  
  // Check if snake head collides with any body segment (excluding the head itself)
  const auto& body = snake.GetBody();
  if (body.size() < 2) {
    return false;  // No body segments to collide with
  }
  
  // Start from index 1 to skip the head
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[0] == body[i]) {  // Head collides with body segment
      return true;
    }
  }
  
  return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * Determines whether the snake's head is at the same position as the food.
 * 
 * @param snake The current state of the snake.
 * @param food The current state of the food.
 * @return true if the snake has consumed the food, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (food.IsConsumed()) {
    return false;  // Food already consumed
  }
  
  return snake.GetHead() == food.GetPosition();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method applies all necessary state transitions, such as growing
 * the snake when food is consumed and regenerating food.
 * 
 * @param snake Reference to the snake whose state may change.
 * @param food Reference to the food whose state may change.
 * @param map The game map (read-only).
 * @return true if the game should continue, false if game over.
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) const {
  // Check for collision first
  if (CheckCollision(snake, map)) {
    return false;  // Game over due to collision
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Consume the food
    food.Consume();
    
    // Generate new food
    food.Generate(map);
  }
  
  // If no collision and no game over condition, continue the game
  return true;
}