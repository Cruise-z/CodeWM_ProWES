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

Rules::Rules() {
  // Constructor implementation - no specific initialization required
}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check for self-collision
  if (snake.IsSelfCollision()) {
    return true;
  }
  
  // Check for boundary collision
  Point head_position = snake.GetHeadPosition();
  return !map.IsValidPosition({head_position.x, head_position.y});
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (food.IsConsumed()) {
    return false;
  }
  
  Point head_position = snake.GetHeadPosition();
  Point food_position = food.GetPosition();
  
  return (head_position.x == food_position.x && head_position.y == food_position.y);
}

bool Rules::UpdateGameState(Snake& snake, Food& food, bool& game_over) const {
  // Check for collisions
  if (CheckCollision(snake, food.GetPosition())) {
    game_over = true;
    return false;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Consume the food
    food.Consume();
  }
  
  // Game continues
  return true;
}