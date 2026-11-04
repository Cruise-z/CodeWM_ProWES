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
#include <stdexcept>

Rules::Rules() {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check if snake head is out of bounds
  Position head_pos = snake.GetHeadPosition();
  if (!map.IsWithinBounds(head_pos)) {
    return true;
  }
  
  // Check if snake has collided with itself
  return snake.HasCollidedWithSelf();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  Position snake_head = snake.GetHeadPosition();
  Position food_pos = food.GetPosition();
  
  // Check if snake head position matches food position
  return (snake_head.x == food_pos.x && snake_head.y == food_pos.y);
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    // In a more complex game, this might trigger a game over state
    // For now, we'll just let the collision handling in Game::Run deal with it
    return;
  }
  
  // Check if food was consumed
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Generate new food at a different position
    // We need to ensure new food doesn't appear on the snake
    Position new_food_pos;
    bool valid_position = false;
    
    while (!valid_position) {
      new_food_pos = food.Generate(map);
      valid_position = true;
      
      // Check if new food position overlaps with snake
      const auto snake_body = snake.GetBody();
      for (const auto& segment : snake_body) {
        if (segment.x == new_food_pos.x && segment.y == new_food_pos.y) {
          valid_position = false;
          break;
        }
      }
    }
  }
}