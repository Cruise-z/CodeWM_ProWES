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
  Point head_position = snake.GetHeadPosition();
  
  // Check if head is out of bounds
  if (!map_.IsWithinBounds(head_position)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  std::vector<Point> body_segments = snake.GetBodySegments();
  // Skip the first element (head) when checking for collisions
  auto head_it = body_segments.begin();
  ++head_it; // Move to the first body segment
  
  return std::find(head_it, body_segments.end(), head_position) != body_segments.end();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  return food.IsConsumed(snake);
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Check for collisions
  if (CheckCollision(*snake)) {
    // Collision handling would go here in a more complex implementation
    // For now, we just return as the game loop handles termination
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(*snake, *food)) {
    snake->Grow();
    food->Generate(map);
  }
}