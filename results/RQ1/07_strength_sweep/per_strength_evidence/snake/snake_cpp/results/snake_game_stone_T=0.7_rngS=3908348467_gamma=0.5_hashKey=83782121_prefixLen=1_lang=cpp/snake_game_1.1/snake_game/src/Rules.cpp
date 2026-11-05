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

// Define static constants
const bool Rules::kDefaultGameRunningState = true;

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules()
    : is_game_running_(kDefaultGameRunningState) {}

/**
 * @brief Checks for collisions between the snake and game boundaries or itself.
 * 
 * Determines if the snake's head has collided with the map boundaries
 * or with any of its own body segments.
 * 
 * @param snake The snake entity to check for collisions
 * @param map The game map to check against
 * @return bool True if a collision occurred, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Snake::Position head_pos = snake.GetHeadPosition();
  
  // Check if head is outside the map boundaries
  if (!map.IsValidPosition(head_pos)) {
    return true;
  }
  
  // Check if head collides with any body segment
  Snake::Body body = snake.GetBody();
  // Skip the head (index 0) when checking for self-collision
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i] == head_pos) {
      return true;
    }
  }
  
  return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines if the snake's head position matches the food position.
 * 
 * @param snake The snake entity to check
 * @param food The food item to check against
 * @return bool True if food was consumed, false otherwise
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Only check if food is not already consumed
  if (food.IsConsumed()) {
    return false;
  }
  
  // Compare snake head position with food position
  return snake.GetHeadPosition() == food.GetPosition();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles state transitions such as growing the snake
 * when food is consumed, or ending the game when a collision occurs.
 * 
 * @param snake The snake entity to update
 * @param food The food item to update
 * @param map The game map (used for boundary checks)
 * @return bool True if the game should continue, false if game over
 */
bool Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Check for collisions
  if (CheckCollision(*snake, map)) {
    is_game_running_ = false;
    return false;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(*snake, *food)) {
    snake->Grow();
    food->Consume();
  }
  
  return is_game_running_;
}