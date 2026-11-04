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

bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Position head = snake.get_head();
  
  // Check if head collides with map boundaries
  if (!map.is_within_bounds(head)) {
    return true;
  }
  
  // Check if head collides with any part of the snake's body (excluding head)
  const std::vector<Position> body = snake.get_body();
  // Skip the first element (head) when checking for collisions
  auto body_begin = body.begin() + 1;
  auto body_end = body.end();
  
  // Check if head position matches any body segment
  return std::any_of(
      body_begin,
      body_end,
      [&head](const Position& pos) {
        return pos == head;
      });
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  Position head = snake.get_head();
  
  // Get the food position
  Position food_pos = food.get_position();
  
  // Check if they match
  return head == food_pos;
}

void Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // In this simplified version, we don't modify any internal state here
  // But in a full implementation, this could handle scoring, level progression, etc.
  // For now, we just ensure the game continues running
  // unless a collision was detected in check_collision
}