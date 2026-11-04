#ifndef RULES_H
#define RULES_H

#include <vector>
#include <array>

class Rules {
private:
    // 3x3 board represented as a vector of integers
    // 0 = empty, 1 = player1 mark, 2 = player2 mark
    std::array<int, 9> board;

public:
    // Constructor initializes empty board
    Rules();

    // Check if there's a winner
    bool check_win() const;

    // Check if the game is a draw
    bool check_draw() const;

    // Get the current board state
    const std::array<int, 9>& get_board() const;

    // Place a mark on the board (helper method for testing)
    void place_mark(int position, int player);

    // Reset the board to initial state
    void reset_board();
};

#endif // RULES_H