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

#ifndef INCLUDE_FOOD_H_
#define INCLUDE_FOOD_H_

#include "Game.h"
#include "Snake.h"
#include <random>

/// @brief Position structure representing coordinates
struct Position {
  int x;
  int y;
  
  /// @brief Default constructor
  Position() : x(0), y(0) {}
  
  /// @brief Parameterized constructor
  Position(int x_val, int y_val) : x(x_val), y(y_val) {}
};

/// @brief Food entity class
class Food {
 public:
  /// @brief Constructor initializes food
  Food();

  /// @brief Generate food at a random position
  /// @return Position where food is generated
  Position Generate();

  /// @brief Consume food (currently does nothing, but can be extended)
  void Consume();

 private:
  /// @brief Random number generator for food placement
  std::mt19937 rng_;
  
  /// @brief Uniform distribution for random positions
  std::uniform_int_distribution<int> dist_x_;
  std::uniform_int_distribution<int> dist_y_;
};

#endif  // INCLUDE_FOOD_H_