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

Rules::Rules() : move_count_(0) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check for self-collision
  if (snake.IsSelfCollision()) {
    return true;
  }
  
  // Check for boundary collision
  Point head = snake.GetHead();
  return !map.IsWithinBounds(head);
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (food.IsConsumed()) {
    return false;
  }
  
  Point head = snake.GetHead();
  Point food_pos = food.GetPosition();
  
  return (head.x == food_pos.x && head.y == food_pos.y);
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Increment move counter
  move_count_++;
  
  // Check if max moves reached (for demonstration purposes)
  if (move_count_ >= kMaxMoves) {
    // In a real game, this might trigger a game over condition
    // For now, we'll just reset the counter
    move_count_ = 0;
  }
  
  // Handle food consumption
  if (CheckFoodConsumption(snake, food)) {
    snake.Grow();
    food.Consume();
    // Generate new food after consumption
    food.Generate(snake, Point(map.GetWidth(), map.GetHeight()));
  }
}