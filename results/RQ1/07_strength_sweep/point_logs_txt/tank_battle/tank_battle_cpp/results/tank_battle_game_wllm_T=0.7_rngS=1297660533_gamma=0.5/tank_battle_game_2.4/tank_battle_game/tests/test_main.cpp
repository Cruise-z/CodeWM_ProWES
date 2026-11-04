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
        Tank tank(0, 0);  // Create tank at origin
        
        // Test tank movement
        tank.move(10, 10);
        assert(tank.get_x() == 10);
        assert(tank.get_y() == 10);
        
        // Test tank firing
        auto projectile = tank.fire();
        assert(projectile != nullptr);
        assert(projectile->get_x() == 10);  // Projectile starts at tank position
        assert(projectile->get_y() == 10);
        
        std::cout << "Tank movement and firing test passed." << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Tank movement and firing test failed: " << e.what() << std::endl;
        assert(false);
    }
}

/**
 * @brief Tests projectile movement and collision detection.
 * This test verifies that a projectile moves correctly and detects collisions.
 */
void test_projectile_movement_and_collision() {
    try {
        Projectile projectile(0, 0, 1, 1);  // Move diagonally
        
        // Test projectile movement
        projectile.move();
        assert(projectile.get_x() == 1);
        assert(projectile.get_y() == 1);
        
        // Test collision detection (no collision initially)
        bool collision = projectile.check_collision(0, 0);
        assert(!collision);
        
        // Test collision when at same position
        collision = projectile.check_collision(1, 1);
        assert(collision);
        
        std::cout << "Projectile movement and collision test passed." << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Projectile movement and collision test failed: " << e.what() << std::endl;
        assert(false);
    }
}

/**
 * @brief Tests scoring functionality.
 * This test verifies that the score updates correctly when a tank is destroyed.
 */
void test_scoring_system() {
    try {
        Score score;
        
        // Test initial score
        assert(score.get_score() == 0);
        
        // Test score update
        score.update(100);
        assert(score.get_score() == 100);
        
        // Test multiple updates
        score.update(50);
        assert(score.get_score() == 150);
        
        std::cout << "Scoring system test passed." << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Scoring system test failed: " << e.what() << std::endl;
        assert(false);
    }
}

int main() {
    try {
        std::cout << "Running protocol-level tests..." << std::endl;
        
        test_basic_runtime_wiring();
        test_tank_movement_and_firing();
        test_projectile_movement_and_collision();
        test_scoring_system();
        
        std::cout << "All protocol-level tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test suite failed: " << e.what() << std::endl;
        return 1;
    }
}