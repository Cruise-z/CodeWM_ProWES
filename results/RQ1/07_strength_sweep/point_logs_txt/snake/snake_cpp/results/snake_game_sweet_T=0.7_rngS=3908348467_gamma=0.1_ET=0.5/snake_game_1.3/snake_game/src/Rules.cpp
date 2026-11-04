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

Rules::Rules()
    : is_running_(true) {
}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Point head = snake.GetHeadPosition();
  
  // Check if head is outside map boundaries
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if snake collides with itself
  // We skip the first segment (head) since it's allowed to collide with itself
  // Actually, let's re-evaluate this - snake should not be able to eat its own head
  // But it's okay for the head to hit the body (which means collision)
  // So we check if head position matches any body segment except the head itself
  for (size_t i = 1; i < snake.GetLength(); ++i) {
    if (snake.body_[i].x == head.x && snake.body_[i].y == head.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  Point head = snake.GetHeadPosition();
  
  // Get the food's position
  Point food_pos = food.GetPosition();
  
  // Check if head position matches food position
  return (head.x == food_pos.x && head.y == food_pos.y);
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map, int32_t& score) const {
  // Check for collision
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
    
    // Generate new food
    food.Generate(snake, map.GetWidth(), map.GetHeight());
    
    // Increase score
    score++;
  }
  
  return is_running_;
}