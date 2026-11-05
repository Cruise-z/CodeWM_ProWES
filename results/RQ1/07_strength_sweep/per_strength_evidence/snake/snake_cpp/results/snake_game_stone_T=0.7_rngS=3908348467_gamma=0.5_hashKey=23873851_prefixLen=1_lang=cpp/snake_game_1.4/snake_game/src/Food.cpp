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
#include <random>

/**
 * @brief Constructs a new Food object.
 * 
 * Initializes the food at a default position.
 */
Food::Food() : x_(5), y_(5) {}

/**
 * @brief Generates new food at a random position.
 * 
 * Places the food at a new random location on the game map.
 */
void Food::generate() {
  // Generate a random position between 0 and 19 for both x and y coordinates
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis(0, 19);
  
  x_ = dis(gen);
  y_ = dis(gen);
}

/**
 * @brief Handles food consumption by the snake.
 * 
 * This method is called when the snake eats the food.
 * It typically triggers the generation of new food.
 */
void Food::consume() {
  // When food is consumed, we simply generate new food at a random position
  generate();
}

/**
 * @brief Gets the x-coordinate of the food position.
 * 
 * @return int The x-coordinate of the food position
 */
int Food::get_x() const {
  return x_;
}

/**
 * @brief Gets the y-coordinate of the food position.
 * 
 * @return int The y-coordinate of the food position
 */
int Food::get_y() const {
  return y_;
}