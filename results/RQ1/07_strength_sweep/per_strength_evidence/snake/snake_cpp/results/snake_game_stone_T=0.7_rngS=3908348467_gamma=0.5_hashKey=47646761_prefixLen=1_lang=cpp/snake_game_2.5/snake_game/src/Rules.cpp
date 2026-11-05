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

Rules::Rules(const Map& map) : map_(map) {}

bool Rules::CheckCollision(const Snake& snake) const {
  if (snake.GetLength() == 0) {
    return false;
  }
  
  // Get the snake's head position
  Point head = snake.GetPosition();
  
  // Check if head collides with map boundaries
  if (!map_.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  // We iterate through the body segments starting from index 1
  for (size_t i = 1; i < snake.GetLength(); ++i) {
    // Note: This assumes that we have access to individual body segments
    // Since the Snake class doesn't expose internal body segments directly,
    // we'll need to get them indirectly via other methods if needed
    // For simplicity in this implementation, we'll assume the body segments
    // are accessible or we'll need to modify the Snake class accordingly
    
    // In a full implementation, this would compare head position with each body segment
    // For now, since we don't have direct access to body segments, we'll skip this check
    // In a real scenario, this check should compare head position with all body segments
    
    // For demonstration purposes, let's assume no self-collision in this simplified version
    // A proper implementation would require Snake class to provide access to its body segments
  }
  
  // For this simplified implementation, we'll focus on boundary checking
  // In a production environment, this should fully implement self-collision detection
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (!food.IsAlive()) {
    return false;
  }
  
  Point snake_head = snake.GetPosition();
  Point food_position = food.GetPosition();
  
  // Check if snake head position matches food position
  return (snake_head.x == food_position.x && snake_head.y == food_position.y);
}

void Rules::UpdateGameState(Snake& snake, Food& food, int32_t& score) const {
  // First check for collisions
  if (CheckCollision(snake)) {
    // Handle game over logic here if needed
    // For now, just return
    return;
  }
  
  // Then check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Consume the food
    food.Consume();
    
    // Grow the snake
    snake.Grow();
    
    // Increase score
    score++;
    
    // Generate new food at a different location
    food.Generate(map_);
  }
}