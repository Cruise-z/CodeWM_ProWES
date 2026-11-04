#include <cassert>
#include <iostream>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test ensures that the main components can be instantiated
    // and that the basic game flow can be executed without exceptions
    try {
        Game game;
        // If we get here without exception, the wiring is correct
        assert(true); // Placeholder assertion
    } catch (...) {
        assert(false && "Runtime wiring failed");
    }
}

// Test one small core rule: snake movement
void test_snake_movement() {
    try {
        Snake snake;
        // Test initial position
        auto initial_pos = snake.get_position();
        assert(initial_pos.size() == 1);
        assert(initial_pos[0].first == 0 && initial_pos[0].second == 0);
        
        // Test movement
        snake.move(Direction::RIGHT);
        auto pos_after_move = snake.get_position();
        assert(pos_after_move.size() == 1);
        assert(pos_after_move[0].first == 1 && pos_after_move[0].second == 0);
        
        // Test growth
        snake.grow();
        auto pos_after_grow = snake.get_position();
        assert(pos_after_grow.size() == 2);
        assert(pos_after_grow[0].first == 1 && pos_after_grow[0].second == 0);
        assert(pos_after_grow[1].first == 0 && pos_after_grow[1].second == 0);
        
    } catch (...) {
        assert(false && "Snake movement test failed");
    }
}

// Test food generation
void test_food_generation() {
    try {
        Food food;
        auto position = food.get_position();
        // Just verify that position is valid (we don't know exact values due to randomness)
        assert(position.first >= 0 && position.second >= 0);
        
        // Consume food
        food.consume();
        // After consumption, food should regenerate (this is implicit in the design)
        // We just verify no exceptions were thrown
        assert(true); // Placeholder assertion
        
    } catch (...) {
        assert(false && "Food generation test failed");
    }
}

// Test map boundaries
void test_map_boundaries() {
    try {
        Map map(10, 10);
        // Verify map dimensions
        assert(map.get_width() == 10);
        assert(map.get_height() == 10);
        
        // Test boundary checking
        bool valid = map.is_valid_position({5, 5});
        assert(valid == true);
        
        valid = map.is_valid_position({-1, 5});
        assert(valid == false);
        
        valid = map.is_valid_position({5, 10});
        assert(valid == false);
        
    } catch (...) {
        assert(false && "Map boundaries test failed");
    }
}

// Test game rules
void test_game_rules() {
    try {
        Rules rules;
        // Test collision detection with boundaries
        bool collision = rules.check_collision({-1, 5}, Map(10, 10));
        assert(collision == true);
        
        collision = rules.check_collision({5, 5}, Map(10, 10));
        assert(collision == false);
        
        // Test food consumption (simplified)
        bool food_consumed = rules.check_food_consumption({0, 0}, {0, 0});
        assert(food_consumed == true);
        
        food_consumed = rules.check_food_consumption({0, 0}, {1, 1});
        assert(food_consumed == false);
        
    } catch (...) {
        assert(false && "Game rules test failed");
    }
}

int main() {
    try {
        std::cout << "Running protocol-level tests...\n";
        
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed\n";
        
        test_snake_movement();
        std::cout << "✓ Snake movement test passed\n";
        
        test_food_generation();
        std::cout << "✓ Food generation test passed\n";
        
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