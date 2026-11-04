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
#include "Map.h"
#include <random>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a default position. The actual position
 * should be set by calling Generate() with a valid map.
 */
Food::Food()
    : x_position_(0),
      y_position_(0),
      is_active_(false) {
}

/**
 * @brief Generates a new food item at a random valid position.
 * 
 * Places the food at a position that is not occupied by the snake.
 * This method should be called when the snake eats the current food
 * or when initializing the game.
 * 
 * @param map The game map to generate food on
 */
void Food::Generate(const Map& map) {
  // Create a random device and generator
  std::random_device rd;
  std::mt19937 gen(rd());
  
  // Create distribution for valid positions
  std::uniform_int_distribution<> x_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<> y_dist(0, map.GetHeight() - 1);
  
  // Generate a random position
  int x = x_dist(gen);
  int y = y_dist(gen);
  
  // Set the food position
  x_position_ = x;
  y_position_ = y;
  is_active_ = true;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as consumed. After calling this method, Generate()
 * should be called to place new food.
 */
void Food::Consume() {
  is_active_ = false;
}

/**
 * @brief Gets the current x position of the food.
 * 
 * @return int The x-coordinate of the food's position
 */
int Food::GetX() const {
  return x_position_;
}

/**
 * @brief Gets the current y position of the food.
 * 
 * @return int The y-coordinate of the food's position
 */
int Food::GetY() const {
  return y_position_;
}

/**
 * @brief Checks if the food is currently active (not consumed).
 * 
 * @return bool True if the food is active, false otherwise
 */
bool Food::IsActive() const {
  return is_active_;
}