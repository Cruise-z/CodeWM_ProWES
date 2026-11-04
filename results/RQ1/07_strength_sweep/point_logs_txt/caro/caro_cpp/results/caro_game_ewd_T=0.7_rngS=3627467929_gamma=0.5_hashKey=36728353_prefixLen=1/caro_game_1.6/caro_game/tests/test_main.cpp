#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <cassert>
#include <iostream>

int main() {
    // Test basic runtime wiring
    {
        Game game;
        // Just verify we can create and use the game object
        // No explicit functionality tested here since it's just wiring
        std::cout << "Basic game object creation successful" << std::endl;
    }

    // Test one small core rule: check_win functionality
    {
        // Create players
        Player player1;
        Player player2;
        
        // Create rules
        Rules rules;
        
        // Test empty board (should not have winner)
        std::vector<int> empty_board(9, 0);
        assert(!rules.check_win(empty_board));
        std::cout << "Empty board correctly returns no winner" << std::endl;
        
        // Test winning condition (row)
        std::vector<int> winning_board(9, 0);
        winning_board[0] = 1; winning_board[1] = 1; winning_board[2] = 1;
        assert(rules.check_win(winning_board));
        std::cout << "Row win condition correctly detected" << std::endl;
        
        // Test winning condition (column)
        std::vector<int> winning_board_col(9, 0);
        winning_board_col[0] = 2; winning_board_col[3] = 2; winning_board_col[6] = 2;
        assert(rules.check_win(winning_board_col));
        std::cout << "Column win condition correctly detected" << std::endl;
        
        // Test winning condition (diagonal)
        std::vector<int> winning_board_diag(9, 0);
        winning_board_diag[0] = 1; winning_board_diag[4] = 1; winning_board_diag[8] = 1;
        assert(rules.check_win(winning_board_diag));
        std::cout << "Diagonal win condition correctly detected" << std::endl;
        
        // Test non-winning board
        std::vector<int> non_winning_board(9, 0);
        non_winning_board[0] = 1; non_winning_board[1] = 2; non_winning_board[2] = 1;
        assert(!rules.check_win(non_winning_board));
        std::cout << "Non-winning board correctly identified" << std::endl;
    }

    std::cout << "All tests passed!" << std::endl;
    return 0;
}