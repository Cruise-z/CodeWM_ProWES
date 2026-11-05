#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test ensures that the basic runtime setup works correctly
    // by creating a game instance and calling start and end game methods
    Game game;
    
    // These calls should not throw exceptions and should complete successfully
    game.start_game();
    game.end_game();
    
    std::cout << "Runtime wiring test passed\n";
}

// Test one small core rule
void test_core_rule() {
    // Test the basic win condition checking functionality
    Rules rules;
    
    // Create a simple board state where player 1 has won
    // Using a 3x3 board representation where 1 represents player 1 marks
    // and 2 represents player 2 marks
    
    // Board layout (0-8): [0][1][2]
    //                          [3][4][5]
    //                          [6][7][8]
    
    // Winning condition: horizontal line for player 1
    std::vector<int> winning_board = {1, 1, 1, 0, 0, 0, 0, 0, 0};
    
    // Test if the winning board correctly identifies a winner
    assert(rules.check_win(winning_board) == true);
    
    // Test a non-winning board
    std::vector<int> non_winning_board = {1, 0, 0, 0, 2, 0, 0, 0, 0};
    assert(rules.check_win(non_winning_board) == false);
    
    std::cout << "Core rule test passed\n";
}

int main() {
    try {
        test_runtime_wiring();
        test_core_rule();
        std::cout << "All tests passed successfully!\n";
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}