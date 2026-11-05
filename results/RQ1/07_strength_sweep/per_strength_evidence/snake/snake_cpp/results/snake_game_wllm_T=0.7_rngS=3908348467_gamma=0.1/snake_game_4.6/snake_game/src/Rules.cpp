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

Rules::Rules() : is_running_(true) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Position head = snake.GetHead();
  
  // Check if head collides with boundaries
  if (!map.IsValidPosition(head)) {
    return true;
  }
  
  // Check if head collides with body (excluding the head itself)
  std::vector<Position> body_positions = snake.GetPositions();
  body_positions.erase(body_positions.begin()); // Remove head from body positions
  
  return std::find(body_positions.begin(), body_positions.end(), head) 
         != body_positions.end();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If food is already consumed, it cannot be consumed again
  if (food.IsConsumed()) {
    return false;
  }
  
  // Get the snake's head position
  Position head = snake.GetHead();
  
  // Get the food's position
  Position food_pos = food.GetPosition();
  
  // Check if head position matches food position
  return head == food_pos;
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    is_running_ = false;
    return false;
  }
  
  // Check if food was consumed
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Mark food as consumed
    food.Consume();
    
    // Generate new food at a random position
    food.Generate(map.GetWidth(), map.GetHeight());
  }
  
  // Move the snake
  // Note: In a real implementation, this would take a direction parameter
  // For now, we'll just move in a fixed direction (right)
  snake.Move({1, 0});
  
  return is_running_;
}