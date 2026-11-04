#include <gtest/gtest.h>
#include "Game.h"
#include "Player.h"
#include "Rules.h"

// Test basic runtime wiring - ensure Game can be instantiated and methods can be called
TEST(GameTest, CanInstantiateAndCallMethods) {
    Game game;
    
    // These calls should not crash
    game.start_game();
    game.end_game();
}

// Test one small core rule - check win condition
TEST(RulesTest, CheckWinCondition) {
    Rules rules;
    
    // Create a simple board state where X wins
    std::vector<std::vector<char>> board = {
        {'X', 'X', 'X'},
        {'O', 'O', ' '},
        {' ', ' ', ' '}
    };
    
    // Check if X wins (should return true)
    EXPECT_TRUE(rules.check_win(board, 'X'));
    
    // Check if O wins (should return false)
    EXPECT_FALSE(rules.check_win(board, 'O'));
    
    // Test another win condition for O
    board = {
        {'O', 'X', 'X'},
        {'O', ' ', ' '},
        {'O', ' ', ' '}
    };
    
    EXPECT_TRUE(rules.check_win(board, 'O'));
    
    // Test no winner
    board = {
        {'X', 'O', 'X'},
        {'O', 'X', 'O'},
        {'O', 'X', 'O'}
    };
    
    EXPECT_FALSE(rules.check_win(board, 'X'));
    EXPECT_FALSE(rules.check_win(board, 'O'));
}