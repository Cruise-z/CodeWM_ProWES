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
  // Get the head position
  Point head = snake.GetHeadPosition();
  
  // Check if head collides with boundaries
  if (!map_.IsValidPosition(head)) {
    return true;
  }
  
  // Check if head collides with body (excluding the head itself)
  std::vector<Point> body_segments = snake.GetBodySegments();
  // Skip the first element (head) when checking for collisions with body
  auto head_it = body_segments.begin();
  ++head_it; // Move to second element (first body segment)
  
  // Check if head position matches any body segment
  return std::find(head_it, body_segments.end(), head) != body_segments.end();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If food is not available, it cannot be consumed
  if (!food.IsAvailable()) {
    return false;
  }
  
  // Get the head position of the snake
  Point head = snake.GetHeadPosition();
  
  // Get the position of the food
  Point food_pos = food.GetPosition();
  
  // Check if snake head is at the same position as food
  return head == food_pos;
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // This method could be extended to handle more complex game state updates
  // For now, it just ensures the snake and food are properly updated
  
  // Validate inputs
  if (!snake || !food) {
    return;
  }
  
  // In a more complex implementation, this might handle:
  // - Score updates
  // - Level progression
  // - Game over conditions beyond collision
  // - Power-up effects
  // - AI behavior for computer-controlled snakes
  
  // Currently, this function acts as a placeholder for potential future extensions
  // The actual game state updates happen in the Game::Run() method
}