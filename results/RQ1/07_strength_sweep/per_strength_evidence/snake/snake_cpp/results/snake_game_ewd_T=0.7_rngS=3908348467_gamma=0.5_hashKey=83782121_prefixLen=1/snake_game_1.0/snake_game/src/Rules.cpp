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
Rules::Rules() : is_running_(true) {}

/**
 * @brief Checks for collisions between the snake and game boundaries or itself.
 * 
 * Determines if the snake has collided with the map boundaries or with its own body.
 * 
 * @param snake The snake to check for collisions.
 * @param map The game map to check against.
 * @return bool True if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  auto head_position = snake.GetPosition();
  
  // Check if head is outside the map boundaries
  if (!map.IsValidPosition(head_position)) {
    return true;
  }
  
  // Check if head collides with any body segment
  auto segments = snake.GetSegments();
  // Skip the first segment (head) when checking for self-collision
  for (size_t i = 1; i < segments.size(); ++i) {
    if (segments[i] == head_position) {
      return true;
    }
  }
  
  return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines if the snake's head is currently positioned at the same location as the food.
 * 
 * @param snake The snake to check.
 * @param food The food item to check against.
 * @return bool True if food was consumed, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if food is available and snake head is at the same position
  if (!food.IsAvailable()) {
    return false;
  }
  
  auto snake_head = snake.GetPosition();
  auto food_position = food.GetPosition();
  
  return snake_head == food_position;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles the state transitions in the game, such as growing the snake
 * when food is consumed or ending the game when a collision occurs.
 * 
 * @param snake Reference to the snake whose state may change.
 * @param food Reference to the food that may be consumed.
 * @param map Reference to the map for boundary checks.
 * @return bool True if the game should continue, false if the game is over.
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    is_running_ = false;
    return false;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Consume the food
    food.Consume();
  }
  
  return is_running_;
}