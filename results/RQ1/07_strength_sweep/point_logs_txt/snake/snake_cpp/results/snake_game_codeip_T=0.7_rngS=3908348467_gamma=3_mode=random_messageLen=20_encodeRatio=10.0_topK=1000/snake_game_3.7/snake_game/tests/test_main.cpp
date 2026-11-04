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
    
    // Try to consume when no food exists
    bool consumed_again = food.consume();
    assert(consumed_again == false);
}

// Test map boundaries
void test_map_boundaries() {
    Map map(10, 10);
    
    // Check boundaries
    assert(map.get_width() == 10);
    assert(map.get_height() == 10);
    
    // Test if position is within bounds
    Position pos1{5, 5};
    assert(map.is_within_bounds(pos1) == true);
    
    Position pos2{-1, 5};
    assert(map.is_within_bounds(pos2) == false);
    
    Position pos3{5, 10};
    assert(map.is_within_bounds(pos3) == false);
}

// Test game rules
void test_game_rules() {
    Rules rules;
    
    // Test collision detection with wall
    Position wall_collision_pos{0, 0};
    assert(rules.check_collision(wall_collision_pos, 10, 10) == true);
    
    // Test no collision
    Position no_collision_pos{5, 5};
    assert(rules.check_collision(no_collision_pos, 10, 10) == false);
    
    // Test food consumption
    Position food_pos{3, 3};
    Position snake_head_pos{3, 3};
    assert(rules.check_food_consumption(food_pos, snake_head_pos) == true);
    
    Position not_eating_pos{3, 4};
    assert(rules.check_food_consumption(not_eating_pos, snake_head_pos) == false);
    
    // Test update game state
    GameState initial_state = GameState::PLAYING;
    GameState updated_state = rules.update_game_state(initial_state, false, false);
    assert(updated_state == GameState::PLAYING);
    
    GameState game_over_state = rules.update_game_state(GameState::PLAYING, true, false);
    assert(game_over_state == GameState::GAME_OVER);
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
        
        test_game_rules();
        std::cout << "✓ Game rules test passed\n";
        
        std::cout << "All protocol-level tests passed!\n";
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
}