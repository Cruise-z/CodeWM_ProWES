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
#include <stdexcept>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a default position and state.
 */
Food::Food()
    : position_{0, 0},
      active_(false),
      rng_(std::random_device{}()) {
}

/**
 * @brief Generates new food at a random position on the map.
 * 
 * The new food position is chosen randomly, ensuring it does not
 * overlap with the snake's current body positions.
 * 
 * @param snake The snake object to avoid placing food on top of.
 * @param map_width The width of the game map.
 * @param map_height The height of the game map.
 */
void Food::generate(const Snake& snake, int map_width, int map_height) {
  if (map_width <= 0 || map_height <= 0) {
    throw std::invalid_argument("Map dimensions must be positive");
  }

  // Create a list of all possible positions
  std::vector<Position> possible_positions;
  for (int x = 0; x < map_width; ++x) {
    for (int y = 0; y < map_height; ++y) {
      possible_positions.emplace_back(x, y);
    }
  }

  // Remove positions occupied by the snake
  auto snake_body = snake.get_body();
  possible_positions.erase(
      std::remove_if(possible_positions.begin(), possible_positions.end(),
                     [&snake_body](const Position& pos) {
                       return std::find(snake_body.begin(), snake_body.end(), pos) != 
                              snake_body.end();
                     }),
      possible_positions.end());

  // If no valid positions remain, throw an exception
  if (possible_positions.empty()) {
    throw std::runtime_error("No valid positions available for food generation");
  }

  // Choose a random position from the remaining valid positions
  std::uniform_int_distribution<size_t> dist(0, possible_positions.size() - 1);
  position_ = possible_positions[dist(rng_)];
  active_ = true;
}

/**
 * @brief Consumes the food, making it disappear.
 * 
 * This method is called when the snake eats the food.
 */
void Food::consume() {
  active_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Position The coordinates of the food.
 */
Position Food::get_position() const {
  return position_;
}

/**
 * @brief Checks if the food is currently active (visible and consumable).
 * 
 * @return bool True if the food is active, false otherwise.
 */
bool Food::is_active() const {
  return active_;
}

/**
 * @brief Sets the position of the food.
 * 
 * @param pos The new position for the food.
 */
void Food::set_position(const Position& pos) {
  position_ = pos;
  active_ = true;
}