#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring by creating objects and calling methods
void test_runtime_wiring() {
    // Create game components
    Game game;
    
    // Verify that we can instantiate all core components
    Snake snake;
    Food food;
    Map map;
    Rules rules;
    
    // Test that basic methods can be called without crashing
    snake.move();
    food.generate();
    map.draw();
    rules.check_collision();
    rules.check_food_consumption();
    rules.update_game_state();
    
    std::cout << "Runtime wiring test passed\n";
}

// Test one small core rule: snake growth after eating food
void test_snake_growth_rule() {
    Snake snake;
    Food food;
    Rules rules;
    
    // Initially snake has one segment
    assert(snake.get_length() == 1);
    
    // Simulate food consumption
    snake.grow();
    
    // After growing, snake should have two segments
    assert(snake.get_length() == 2);
    
    std::cout << "Snake growth rule test passed\n";
}

int main() {
    std::cout << "Running protocol tests...\n";
    
    test_runtime_wiring();
    test_snake_growth_rule();
    
    std::cout << "All tests passed!\n";
    return 0;
}