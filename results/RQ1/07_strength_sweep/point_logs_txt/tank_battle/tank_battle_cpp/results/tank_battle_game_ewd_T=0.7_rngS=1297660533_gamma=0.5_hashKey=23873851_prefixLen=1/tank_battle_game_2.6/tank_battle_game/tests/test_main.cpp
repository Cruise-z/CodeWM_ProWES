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

// Test basic runtime wiring - ensure we can instantiate and run the game engine
void test_game_engine_initialization() {
    GameEngine engine;
    // The engine should initialize without throwing exceptions
    assert(true); // Placeholder for actual test logic
}

// Test one small core rule - verify that a tank can move
void test_tank_movement() {
    Tank tank;
    // Verify tank has default position
    assert(tank.get_x() == 0);
    assert(tank.get_y() == 0);
    
    // Move the tank
    tank.move(10, 20);
    
    // Verify new position
    assert(tank.get_x() == 10);
    assert(tank.get_y() == 20);
}

// Test one small core rule - verify that a projectile can be created and moved
void test_projectile_creation_and_movement() {
    Projectile projectile(0, 0, 5, 5);
    
    // Verify initial position
    assert(projectile.get_x() == 0);
    assert(projectile.get_y() == 0);
    
    // Move the projectile
    projectile.move();
    
    // Verify new position after moving
    assert(projectile.get_x() == 5);
    assert(projectile.get_y() == 5);
}

// Test one small core rule - verify that score updates correctly
void test_score_update() {
    Score score;
    assert(score.get_score() == 0);
    
    score.update(100);
    assert(score.get_score() == 100);
    
    score.update(50);
    assert(score.get_score() == 150);
}

int main() {
    test_game_engine_initialization();
    test_tank_movement();
    test_projectile_creation_and_movement();
    test_score_update();
    return 0;
}