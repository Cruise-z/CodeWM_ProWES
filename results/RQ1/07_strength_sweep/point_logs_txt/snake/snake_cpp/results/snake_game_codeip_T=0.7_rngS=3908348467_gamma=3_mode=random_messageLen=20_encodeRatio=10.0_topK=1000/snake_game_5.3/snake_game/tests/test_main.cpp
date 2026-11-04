#include <cassert>
#include <iostream>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test ensures the basic components can be instantiated and linked
    try {
        Game game;
        // If we get here without exception, wiring is good
        assert(true);
    } catch (...) {
        assert(false && "Runtime wiring failed");
    }
}

// Test one small core rule: snake movement
void test_snake_movement() {
    Snake snake;
    
    // Initial position should be at (0, 0)
    auto initial_pos = snake.get_position();
    assert(initial_pos.x == 0 && initial_pos.y == 0);
    
    // Move right
    snake.move(Direction::RIGHT);
    auto pos_after_move = snake.get_position();
    assert(pos_after_move.x == 1 && pos_after_move.y == 0);
    
    // Move up
    snake.move(Direction::UP);
    pos_after_move = snake.get_position();
    assert(pos_after_move.x == 1 && pos_after_move.y == 1);
    
    // Grow the snake
    snake.grow();
    assert(snake.get_length() == 2);
    
    // Move again
    snake.move(Direction::LEFT);
    pos_after_move = snake.get_position();
    assert(pos_after_move.x == 0 && pos_after_move.y == 1);
}

// Test food generation and consumption
void test_food_generation_and_consumption() {
    Food food;
    
    // Generate food at random position
    auto food_pos = food.generate();
    assert(food_pos.x >= 0 && food_pos.y >= 0);
    
    // Consume the food
    bool consumed = food.consume();
    assert(consumed == true);
    
    // Generate new food
    auto new_food_pos = food.generate();
    assert(new_food_pos.x >= 0 && new_food_pos.y >= 0);
    assert(new_food_pos.x != food_pos.x || new_food_pos.y != food_pos.y);
}

// Test map boundaries
void test_map_boundaries() {
    Map map(10, 10);
    
    // Test valid positions
    Position valid_pos{5, 5};
    assert(map.is_valid_position(valid_pos) == true);
    
    // Test invalid positions
    Position invalid_pos{-1, 5};
    assert(map.is_valid_position(invalid_pos) == false);
    
    Position invalid_pos2{10, 5};
    assert(map.is_valid_position(invalid_pos2) == false);
    
    Position invalid_pos3{5, 10};
    assert(map.is_valid_position(invalid_pos3) == false);
    
    Position invalid_pos4{5, -1};
    assert(map.is_valid_position(invalid_pos4) == false);
}

// Test game rules collision detection
void test_collision_detection() {
    // Create a simple test case
    Snake snake;
    snake.move(Direction::RIGHT); // Position now (1, 0)
    snake.move(Direction::RIGHT); // Position now (2, 0)
    
    Map map(10, 10);
    
    // Check for self collision (snake's head collides with its body)
    bool self_collision = Rules::check_self_collision(snake, map);
    assert(self_collision == false); // Should not collide yet
    
    // Check for wall collision (snake at edge)
    Snake wall_snake;
    for(int i = 0; i < 12; ++i) { // Move past the boundary
        wall_snake.move(Direction::RIGHT);
    }
    
    bool wall_collision = Rules::check_wall_collision(wall_snake, map);
    assert(wall_collision == true); // Should collide with wall
}

int main() {
    try {
        std::cout << "Running protocol-level tests...\n";
        
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed\n";
        
        test_snake_movement();
        std::cout << "✓ Snake movement test passed\n";
        
        test_food_generation_and_consumption();
        std::cout << "✓ Food generation and consumption test passed\n";
        
        test_map_boundaries();
        std::cout << "✓ Map boundaries test passed\n";
        
        test_collision_detection();
        std::cout << "✓ Collision detection test passed\n";
        
        std::cout << "All tests passed successfully!\n";
        
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}