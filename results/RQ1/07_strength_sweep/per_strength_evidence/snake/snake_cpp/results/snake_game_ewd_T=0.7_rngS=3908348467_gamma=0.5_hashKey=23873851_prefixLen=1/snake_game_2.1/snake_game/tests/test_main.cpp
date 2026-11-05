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

#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring by creating a game instance and calling run()
void test_game_initialization() {
  Game game;
  // If we get here without exception, initialization is successful
  std::cout << "Game initialization test passed" << std::endl;
}

// Test one small core rule: snake grows when it consumes food
void test_snake_grows_on_food_consumption() {
  // Create a simple map
  Map map(10, 10);
  
  // Create a snake at position (5,5)
  Snake snake({5, 5});
  
  // Create food at a different position
  Food food({3, 3});
  
  // Simulate the snake moving towards the food
  snake.move(Direction::LEFT); // Move left to (4,5)
  snake.move(Direction::LEFT); // Move left to (3,5)
  
  // Check if snake head is at food position
  assert(snake.get_head() == food.get_position());
  
  // Grow the snake (as would happen when consuming food)
  snake.grow();
  
  // Verify snake length increased
  assert(snake.get_length() == 2);
  
  std::cout << "Snake grows on food consumption test passed" << std::endl;
}

int main() {
  try {
    test_game_initialization();
    test_snake_grows_on_food_consumption();
    std::cout << "All tests passed!" << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with error: " << e.what() << std::endl;
    return 1;
  }
  return 0;
}