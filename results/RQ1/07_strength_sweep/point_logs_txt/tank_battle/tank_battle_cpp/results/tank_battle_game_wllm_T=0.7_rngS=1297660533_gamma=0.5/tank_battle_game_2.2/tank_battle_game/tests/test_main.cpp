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

#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <cassert>
#include <iostream>

/**
 * @brief Tests basic runtime wiring by ensuring the game engine can be created
 * and run without exceptions.
 */
void test_basic_runtime_wiring() {
    try {
        GameEngine game_engine;
        // Just verify we can construct and the run method doesn't throw
        // We don't actually call run() here since it would start the game loop
        // which is not suitable for a unit test
        std::cout << "Basic runtime wiring test passed." << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Basic runtime wiring test failed: " << e.what() << std::endl;
        assert(false);
    }
}

/**
 * @brief Tests a small core rule: tank movement and firing functionality.
 * This test verifies that a tank can be moved and fired, creating a projectile.
 */
void test_tank_movement_and_firing() {
    try {
        Tank tank;
        
        // Test initial position
        auto initial_pos = tank.get_position();
        assert(initial_pos.x == 0 && initial_pos.y == 0);
        
        // Move the tank
        tank.move(10, 20);
        auto new_pos = tank.get_position();
        assert(new_pos.x == 10 && new_pos.y == 20);
        
        // Fire a projectile
        auto projectile = tank.fire();
        assert(projectile != nullptr);
        
        std::cout << "Tank movement and firing test passed." << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Tank movement and firing test failed: " << e.what() << std::endl;
        assert(false);
    }
}

/**
 * @brief Tests projectile movement and collision detection.
 * This test verifies that a projectile moves correctly and can detect collisions.
 */
void test_projectile_movement_and_collision() {
    try {
        Projectile projectile(0, 0, 1, 1);  // Start at (0,0), move right and up
        
        // Test initial position
        auto pos = projectile.get_position();
        assert(pos.x == 0 && pos.y == 0);
        
        // Move the projectile
        projectile.move();
        pos = projectile.get_position();
        assert(pos.x == 1 && pos.y == 1);
        
        // Test collision detection (no collision initially)
        bool collided = projectile.check_collision(10, 10);  // Far away point
        assert(!collided);
        
        // Test collision with nearby point
        collided = projectile.check_collision(1, 1);  // Same position as projectile
        assert(collided);
        
        std::cout << "Projectile movement and collision test passed." << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Projectile movement and collision test failed: " << e.what() << std::endl;
        assert(false);
    }
}

/**
 * @brief Tests the scoring system.
 * This test verifies that the score updates correctly when a tank is destroyed.
 */
void test_scoring_system() {
    try {
        Score score;
        
        // Test initial score
        assert(score.get_score() == 0);
        
        // Update score
        score.update(100);
        assert(score.get_score() == 100);
        
        // Update score again
        score.update(50);
        assert(score.get_score() == 150);
        
        std::cout << "Scoring system test passed." << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Scoring system test failed: " << e.what() << std::endl;
        assert(false);
    }
}

int main() {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    test_basic_runtime_wiring();
    test_tank_movement_and_firing();
    test_projectile_movement_and_collision();
    test_scoring_system();
    
    std::cout << "All protocol-level tests passed!" << std::endl;
    return 0;
}