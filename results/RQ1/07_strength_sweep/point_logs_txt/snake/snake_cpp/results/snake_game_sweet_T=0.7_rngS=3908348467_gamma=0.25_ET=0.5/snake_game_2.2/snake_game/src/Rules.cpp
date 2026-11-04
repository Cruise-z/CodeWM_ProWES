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

Rules::Rules() {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Position head = snake.GetHeadPosition();
  
  // Check if head is outside the map boundaries
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  const std::vector<Position> body = snake.GetBodyPositions();
  // Start from index 1 to skip the head
  for (size_t i = 1; i < body.size(); ++i) {
    if (head.x == body[i].x && head.y == body[i].y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  Position snake_head = snake.GetHeadPosition();
  Position food_pos = food.GetPosition();
  
  // Check if snake head occupies the same position as food
  return (snake_head.x == food_pos.x && snake_head.y == food_pos.y);
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // In a more complex implementation, this could handle:
  // - Updating score
  // - Managing game speed
  // - Checking win conditions
  // For now, we just ensure the snake and food are in valid states
  
  // Ensure snake doesn't exceed maximum length
  if (snake.GetBodyPositions().size() > kMaxSnakeLength) {
    // Remove the tail segment to maintain max length
    std::vector<Position> body = snake.GetBodyPositions();
    body.pop_back();
    // Note: This simplified version doesn't actually update the snake's body
    // A full implementation would need to modify the snake's internal state
  }
  
  // If food was consumed, generate new food
  // This check is typically done before calling UpdateGameState
  // but keeping it here as a placeholder for future enhancements
}