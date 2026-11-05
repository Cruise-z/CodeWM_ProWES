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

// Define static constant
const Rules::GameState Rules::kDefaultGameState = Rules::GameState::kPlaying;

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules with default settings and prepares for game start.
 */
Rules::Rules()
    : game_state_(kDefaultGameState) {
}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * Determines if the snake's head position is invalid due to collision.
 * 
 * @param snake The snake entity to check
 * @param map The game map to check against
 * @return bool True if a collision occurred, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  auto head_pos = snake.GetHeadPosition();
  
  // Check if head is outside map boundaries
  if (!map.IsInsideMap(head_pos)) {
    return true;
  }
  
  // Check if snake collides with itself
  auto body = snake.GetBody();
  // Skip the head (index 0) when checking for self-collision
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i] == head_pos) {
      return true;
    }
  }
  
  return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * Determines if the snake's head position matches the food position.
 * 
 * @param snake The snake entity to check
 * @param food The food item to check against
 * @return bool True if food was consumed, false otherwise
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (!food.IsActive()) {
    return false;
  }
  
  auto head_pos = snake.GetHeadPosition();
  auto food_pos = food.GetPosition();
  
  return head_pos == food_pos;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method evaluates the current game state and transitions it if necessary.
 * It should be called after each game tick to determine if the game should continue.
 * 
 * @param snake The snake entity to evaluate
 * @param food The food item to evaluate
 * @param map The game map to evaluate against
 * @return GameState The updated game state
 */
Rules::GameState Rules::UpdateGameState(const Snake& snake, const Food& food, const Map& map) {
  // Check for collision
  if (CheckCollision(snake, map)) {
    game_state_ = GameState::kGameOver;
    return game_state_;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    game_state_ = GameState::kPlaying;
    return game_state_;
  }
  
  // If no special conditions, continue playing
  game_state_ = GameState::kPlaying;
  return game_state_;
}

/**
 * @brief Gets the current game state.
 * 
 * @return GameState The current state of the game
 */
Rules::GameState Rules::GetGameState() const {
  return game_state_;
}