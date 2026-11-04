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

#include "Food.h"
#include <algorithm>
#include <functional>

Food::Food()
    : position_{0, 0},
      consumed_(true) {  // Initially marked as consumed
}

void Food::Generate(const Snake& snake, int32_t map_width, int32_t map_height) {
  if (!consumed_) {
    return;  // Food already exists, don't overwrite
  }
  
  // Create a lambda to check if a point collides with snake
  auto is_colliding_with_snake = [&snake](int32_t x, int32_t y) -> bool {
    const auto& body = snake.GetBody();
    return std::any_of(body.begin(), body.end(),
                       [x, y](const Point& p) { return p.x == x && p.y == y; });
  };
  
  // Generate a random position until we find one that doesn't collide with snake
  std::random_device rd;
  std::mt19937 gen(rd());
  std::uniform_int_distribution<> dis_x(0, map_width - 1);
  std::uniform_int_distribution<> dis_y(0, map_height - 1);
  
  int32_t x, y;
  do {
    x = dis_x(gen);
    y = dis_y(gen);
  } while (is_colliding_with_snake(x, y));
  
  position_ = {x, y};
  consumed_ = false;
}

Point Food::Consume() {
  if (!consumed_) {
    consumed_ = true;
    return position_;
  }
  return {-1, -1};  // Invalid position if already consumed
}

Point Food::GetPosition() const {
  return position_;
}

bool Food::IsConsumed() const {
  return consumed_;
}