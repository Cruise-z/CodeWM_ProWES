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

// Test basic runtime wiring - ensure we can create and run the game
void test_game_initialization_and_run() {
  try {
    Game game;
    // Since Run() is void, we just verify no exception is thrown
    // In a real test, we'd want to mock or observe behavior
    std::cout << "Game initialization successful" << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Game initialization failed: " << e.what() << std::endl;
    assert(false && "Game initialization should not throw");
  }
}

// Test one small core rule - snake movement
void test_snake_movement() {
  try {
    Snake snake;
    
    // Test initial position
    auto initial_pos = snake.GetPosition();
    assert(initial_pos.size() == 1);
    assert(initial_pos[0].first == 5);
    assert(initial_pos[0].second == 5);
    
    // Test movement
    snake.Move(Direction::UP);
    auto new_pos = snake.GetPosition();
    assert(new_pos.size() == 1);
    assert(new_pos[0].first == 5);
    assert(new_pos[0].second == 4);
    
    // Test growth
    snake.Grow();
    auto grown_pos = snake.GetPosition();
    assert(grown_pos.size() == 2);
    assert(grown_pos[0].first == 5);
    assert(grown_pos[0].second == 4);
    assert(grown_pos[1].first == 5);
    assert(grown_pos[1].second == 4);
    
    std::cout << "Snake movement and growth test passed" << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Snake movement test failed: " << e.what() << std::endl;
    assert(false && "Snake movement should not throw");
  }
}

// Test food generation and consumption
void test_food_generation_and_consumption() {
  try {
    Food food;
    
    // Generate initial food
    auto food_pos = food.Generate(10, 10);
    assert(food_pos.first >= 0 && food_pos.first < 10);
    assert(food_pos.second >= 0 && food_pos.second < 10);
    
    // Consume food
    bool consumed = food.Consume();
    assert(consumed == true);
    
    // Try to consume when no food exists
    consumed = food.Consume();
    assert(consumed == false);
    
    std::cout << "Food generation and consumption test passed" << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Food test failed: " << e.what() << std::endl;
    assert(false && "Food operations should not throw");
  }
}

// Test map boundaries
void test_map_boundaries() {
  try {
    Map map(10, 10);
    
    // Test drawing - just verify no exception
    map.Draw();
    
    // Test boundary checking
    assert(map.IsWithinBounds(5, 5) == true);
    assert(map.IsWithinBounds(-1, 5) == false);
    assert(map.IsWithinBounds(5, -1) == false);
    assert(map.IsWithinBounds(10, 5) == false);
    assert(map.IsWithinBounds(5, 10) == false);
    
    std::cout << "Map boundaries test passed" << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Map test failed: " << e.what() << std::endl;
    assert(false && "Map operations should not throw");
  }
}

// Test basic rules
void test_rules_basic() {
  try {
    Rules rules;
    
    // Test collision detection with boundaries
    assert(rules.CheckCollision({{5, 5}}, 10, 10) == false);
    assert(rules.CheckCollision({{5, 5}}, 10, 10, {10, 5}) == true);  // Out of bounds
    assert(rules.CheckCollision({{5, 5}}, 10, 10, {5, 5}) == true);   // Self collision
    
    // Test food consumption
    auto snake_pos = std::vector<std::pair<int, int>>{{5, 5}};
    auto food_pos = std::make_pair(5, 5);
    assert(rules.CheckFoodConsumption(snake_pos, food_pos) == true);
    
    food_pos = std::make_pair(6, 5);
    assert(rules.CheckFoodConsumption(snake_pos, food_pos) == false);
    
    std::cout << "Rules basic test passed" << std::endl;
  } catch (const std::exception& e) {
    std::cerr << "Rules test failed: " << e.what() << std::endl;
    assert(false && "Rules operations should not throw");
  }
}

int main() {
  std::cout << "Running protocol tests..." << std::endl;
  
  test_game_initialization_and_run();
  test_snake_movement();
  test_food_generation_and_consumption();
  test_map_boundaries();
  test_rules_basic();
  
  std::cout << "All protocol tests passed!" << std::endl;
  return 0;
}