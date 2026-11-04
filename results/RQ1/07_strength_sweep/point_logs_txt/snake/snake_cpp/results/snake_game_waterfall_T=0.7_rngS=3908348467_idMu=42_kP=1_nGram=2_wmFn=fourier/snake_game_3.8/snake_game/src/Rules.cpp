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

// Default constructor
Rules::Rules() = default;

// Check if the snake has collided with the wall or itself
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // First check if snake head is within map bounds
  if (!IsWithinBounds(snake.GetHeadPosition(), map)) {
    return true;
  }

  // Then check if snake head collides with any body segment
  const auto& head = snake.GetHeadPosition();
  const auto& segments = snake.GetSegments();  // This method needs to be added to Snake class
  
  // Start from index 1 to skip the head
  for (size_t i = 1; i < segments.size(); ++i) {
    if (head.x == segments[i].x && head.y == segments[i].y) {
      return true;
    }
  }
  
  return false;
}

// Check if the snake has consumed the food
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (food.IsEaten()) {
    return false;
  }
  
  const auto& snake_head = snake.GetHeadPosition();
  const auto& food_pos = food.GetPosition();
  
  return (snake_head.x == food_pos.x && snake_head.y == food_pos.y);
}

// Update the game state based on current conditions
void Rules::UpdateGameState(bool& game_over, const Snake& snake, const Map& map, const Food& food) const {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    game_over = true;
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // In a real implementation, this might trigger additional logic
    // such as increasing score or speed
  }
}

// Helper method to check if a point is within map bounds
bool Rules::IsWithinBounds(const Point& point, const Map& map) const {
  return (point.x >= 0 && point.x < map.GetWidth() && 
          point.y >= 0 && point.y < map.GetHeight());
}