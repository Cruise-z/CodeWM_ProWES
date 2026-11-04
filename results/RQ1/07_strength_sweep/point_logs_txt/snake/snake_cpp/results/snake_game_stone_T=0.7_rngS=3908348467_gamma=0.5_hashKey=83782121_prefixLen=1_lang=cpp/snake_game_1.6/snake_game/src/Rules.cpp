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
Rules::Rules()
    : game_state_(GameState::kPlaying) {
}

/**
 * @brief Checks if the snake has collided with itself or boundaries.
 * 
 * Determines if the snake's head position is invalid (hitting walls or itself).
 * 
 * @param snake The snake entity to check
 * @param map The game map for boundary checking
 * @return true if collision occurred, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Snake::Position head = snake.GetHeadPosition();
  
  // Check if head is outside map boundaries
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  Snake::Body body = snake.GetBody();
  // Skip the first element (head) when checking for collisions with body
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i] == head) {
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
 * @return true if food was consumed, false otherwise
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Only check if food hasn't been consumed yet
  if (food.IsConsumed()) {
    return false;
  }
  
  // Get positions
  Snake::Position snake_head = snake.GetHeadPosition();
  Food::Position food_pos = food.GetPosition();
  
  // Check if snake head is at the same position as food
  return snake_head == food_pos;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Evaluates the current game state and transitions to appropriate states
 * (e.g., from playing to game over).
 * 
 * @param snake The snake entity to evaluate
 * @param food The food item to evaluate
 * @param map The game map to evaluate
 * @return GameState The updated game state
 */
Rules::GameState Rules::UpdateGameState(const Snake& snake, const Food& food, const Map& map) const {
  // Check for collision
  if (CheckCollision(snake, map)) {
    game_state_ = GameState::kGameOver;
    return game_state_;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Mark food as consumed
    // Note: In a real implementation, this would call food.Consume()
    // But since we're just implementing the rules logic, we just return the state
    // The actual consumption is handled by the game loop
  }
  
  // Game continues playing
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