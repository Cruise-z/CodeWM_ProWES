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

Rules::Rules() {}

bool Rules::CheckCollision(const Position& snake_head, 
                          const std::vector<Position>& obstacles) const {
  // Check if snake head collides with any part of its body
  for (const Position& obstacle : obstacles) {
    if (snake_head.x == obstacle.x && snake_head.y == obstacle.y) {
      return true;
    }
  }
  return false;
}

bool Rules::CheckFoodConsumption(const Position& snake_head,
                                const Position& food_position) const {
  return snake_head.x == food_position.x && snake_head.y == food_position.y;
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Get the current head position
  Position snake_head = snake.GetHeadPosition();
  
  // Check for collisions with self or boundaries
  // For simplicity, we assume obstacles include the snake's body
  std::vector<Position> obstacles = snake.GetBody();
  if (CheckCollision(snake_head, obstacles)) {
    return false;  // Game over due to collision
  }
  
  // Check if food is consumed
  if (CheckFoodConsumption(snake_head, food.GetPosition())) {
    // Consume the food
    food.Consume();
    
    // Grow the snake
    snake.Grow();
    
    // Generate new food at a random position (simplified)
    // In a full implementation, this would be more sophisticated
    Position new_food_pos{map.GetWidth() / 2, map.GetHeight() / 2};
    food.Generate(new_food_pos);
  }
  
  // Check if snake reached maximum length
  if (snake.GetBody().size() > kMaxSnakeLength) {
    return false;  // Game over due to max length
  }
  
  return true;  // Game continues
}