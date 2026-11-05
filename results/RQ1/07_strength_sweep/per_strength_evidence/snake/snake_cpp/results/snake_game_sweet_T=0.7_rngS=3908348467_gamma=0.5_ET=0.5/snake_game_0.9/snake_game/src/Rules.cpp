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
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <algorithm>

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  if (snake.GetPosition().empty()) {
    return false;
  }
  
  // Get the head position
  auto head = snake.GetPosition().front();
  
  // Check boundary collision
  if (!IsWithinBounds(head.first, head.second, map)) {
    return true;
  }
  
  // Check self collision
  return CheckSelfCollision(snake);
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (snake.GetPosition().empty()) {
    return false;
  }
  
  // Get the head position
  auto head = snake.GetPosition().front();
  
  // Compare with food position
  return head == std::make_pair(food.position_.first, food.position_.second);
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Check for collisions
  if (CheckCollision(*snake, map)) {
    // In a more complex game, this might trigger game over logic
    return;
  }
  
  // Check if food is consumed
  if (CheckFoodConsumption(*snake, *food)) {
    snake->Grow();
    food->Generate();
  }
}

bool Rules::IsWithinBounds(int x, int y, const Map& map) const {
  return (x >= 0 && x < map.GetWidth() && y >= 0 && y < map.GetHeight());
}

bool Rules::CheckSelfCollision(const Snake& snake) const {
  if (snake.GetPosition().size() < 2) {
    return false;
  }
  
  // Get the head position
  auto head = snake.GetPosition().front();
  
  // Check if head collides with any other segment
  auto segments = snake.GetPosition();
  segments.erase(segments.begin()); // Remove head from comparison
  
  return std::find(segments.begin(), segments.end(), head) != segments.end();
}