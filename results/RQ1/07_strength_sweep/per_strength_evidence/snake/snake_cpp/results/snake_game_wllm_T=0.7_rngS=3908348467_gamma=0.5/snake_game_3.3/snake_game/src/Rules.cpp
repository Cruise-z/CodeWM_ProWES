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

Rules::Rules() = default;

bool Rules::CheckCollision(const Position& snake_head, 
                          const std::vector<Position>& obstacles) const {
  // Check if snake head collides with any obstacle (including itself)
  return std::any_of(obstacles.begin(), obstacles.end(),
                     [&snake_head](const Position& obstacle) {
                       return obstacle.x == snake_head.x && 
                              obstacle.y == snake_head.y;
                     });
}

bool Rules::CheckFoodConsumption(const Position& snake_head,
                                const Position& food_position) const {
  return snake_head.x == food_position.x && 
         snake_head.y == food_position.y;
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Get the current head position of the snake
  Position snake_head = snake.GetHeadPosition();
  
  // Get all body segments (including head) to check for collisions
  std::vector<Position> obstacles = snake.GetBody();
  
  // Check for collisions with boundaries or self
  if (CheckCollision(snake_head, obstacles) || 
      !map.IsInside(snake_head)) {
    return false;  // Game over
  }
  
  // Check if food was consumed
  Position food_pos = food.GetPosition();
  if (CheckFoodConsumption(snake_head, food_pos)) {
    // Consume the food
    food.Consume();
    
    // Grow the snake
    snake.Grow();
    
    // Generate new food at a random position
    // For simplicity, we'll place it at a fixed position here
    // In a full implementation, this would be randomized
    food.Generate({10, 10});
  }
  
  return true;  // Game continues
}