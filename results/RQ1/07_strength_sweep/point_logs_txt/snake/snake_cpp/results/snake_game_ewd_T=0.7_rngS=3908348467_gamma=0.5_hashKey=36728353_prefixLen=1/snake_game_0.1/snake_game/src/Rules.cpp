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

bool Rules::checkCollision(const Snake& snake) const {
  // Get the head position
  Position head = snake.getHeadPosition();
  
  // Check if head collides with boundaries
  if (!map_.isValidPosition(head)) {
    return true;
  }
  
  // Check if head collides with body (excluding the head itself)
  std::vector<Position> body = snake.getBody();
  // Skip the first element (head) when checking for collision with body
  auto head_it = body.begin();
  ++head_it; // Move to second element (first body segment)
  
  // Check if head position matches any body segment
  return std::find(head_it, body.end(), head) != body.end();
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if food is active and snake's head is at the same position
  if (!food.isActive()) {
    return false;
  }
  
  Position head = snake.getHeadPosition();
  Position food_pos = food.getPosition();
  
  return head == food_pos;
}

void Rules::updateGameState(Snake& snake, Food& food) const {
  // This function is meant to encapsulate state updates based on game rules
  // In a more complex implementation, this might handle scoring, level progression, etc.
  // For now, it's a placeholder that could be extended in the future
}