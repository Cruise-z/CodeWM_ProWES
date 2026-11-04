#ifndef RULES_H
#define RULES_H

#include <array>
#include <vector>

class Rules {
public:
    Rules();
    ~Rules();
    
    /**
     * Check if there is a winner on the board
     * @param board The current state of the board (9 elements representing positions 0-8)
     * @return true if there's a winner, false otherwise
     */
    bool check_win(const std::array<int, 9>& board) const;
    
    /**
     * Check if the game is a draw (board full with no winner)
     * @param board The current state of the board (9 elements representing positions 0-8)
     * @return true if the game is a draw, false otherwise
     */
    bool check_draw(const std::array<int, 9>& board) const;
    
    /**
     * Get the winning player (1 or 2) if there is a winner, 0 otherwise
     * @param board The current state of the board (9 elements representing positions 0-8)
     * @return 1 if player 1 wins, 2 if player 2 wins, 0 otherwise
     */
    int get_winner(const std::array<int, 9>& board) const;

private:
    /**
     * Check if a specific player has won
     * @param board The current state of the board (9 elements representing positions 0-8)
     * @param player The player to check (1 or 2)
     * @return true if the specified player has won, false otherwise
     */
    bool check_player_win(const std::array<int, 9>& board, int player) const;
    
    /**
     * Define winning combinations (rows, columns, diagonals)
     */
    static const std::vector<std::vector<int>> WINNING_COMBINATIONS;
};

#endif // RULES_H