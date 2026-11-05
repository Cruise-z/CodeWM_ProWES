#include <cassert>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring
void test_game_initialization() {
    Game game;
    // Test that game can be constructed without exceptions
    assert(true); // Placeholder for actual assertions
}

// Test one small core rule: bird movement
void test_bird_flap() {
    Bird bird;
    // Test that flap method exists and doesn't crash
    bird.flap();
    assert(true); // Placeholder for actual assertions
}

// Test one small core rule: pipe movement
void test_pipe_move() {
    Pipe pipe;
    // Test that move method exists and doesn't crash
    pipe.move();
    assert(true); // Placeholder for actual assertions
}

// Test one small core rule: score update
void test_score_update() {
    Score score;
    // Test that update method exists and doesn't crash
    score.update();
    assert(true); // Placeholder for actual assertions
}

int main() {
    test_game_initialization();
    test_bird_flap();
    test_pipe_move();
    test_score_update();
    return 0;
}