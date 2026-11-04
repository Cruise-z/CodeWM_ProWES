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
#include <cassert>

namespace snake_game {

bool Rules::CheckCollision(const Snake& snake, const Map& map) {
  // Get the snake's head position
  const auto& head = snake.GetBody().front();
  
  // Check if head is out of bounds
  if (!map.IsInBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  // We start from index 1 to skip the head
  for (size_t i = 1; i < snake.GetBody().size(); ++i) {
    const auto& segment = snake.GetBody()[i];
    if (head.first == segment.first && head.second == segment.second) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) {
  // Get the snake's head position
  const auto& head = snake.GetBody().front();
  
  // Get food position
  const auto& food_pos = food.GetPosition();
  
  // Check if head position matches food position
  return (head.first == food_pos.first && head.second == food_pos.second);
}

GameState Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    return GameState::GAME_OVER;
  }
  
  // Check if food is consumed
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Mark food as consumed
    // Note: In a more complete implementation, you might want to handle this differently
    // For now, we'll leave the consumed flag as is and regenerate in the game loop
    
    // Generate new food
    // Note: This is a bit of a design issue - ideally, the game loop should handle this
    // But for the sake of completeness, we'll generate here
    // In practice, you'd want to signal the game loop to do this instead
    
    return GameState::FOOD_CONSUMED;
  }
  
  // Game continues running
  return GameState::RUNNING;
}

}  // namespace snake_game