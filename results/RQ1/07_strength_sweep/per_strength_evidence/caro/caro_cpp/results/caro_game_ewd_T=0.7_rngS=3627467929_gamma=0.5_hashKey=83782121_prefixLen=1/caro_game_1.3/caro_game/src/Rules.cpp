#include "Rules.h"
#include "Player.h"
#include <vector>
#include <algorithm>

/**
 * Concrete implementation of the Rules class for Tic Tac Toe
 * This class handles the game rules logic including win detection
 */
class TicTacToeRules : public Rules {
private:
    // Store the positions where each player has placed marks
    std::vector<int> player1_positions;
    std::vector<int> player2_positions;
    
    // Define winning combinations for a 3x3 board (0-8)
    static constexpr int WINNING_COMBINATIONS[8][3] = {
        {0, 1, 2}, // top row
        {3, 4, 5}, // middle row
        {6, 7, 8}, // bottom row
        {0, 3, 6}, // left column
        {1, 4, 7}, // middle column
        {2, 5, 8}, // right column
        {0, 4, 8}, // diagonal top-left to bottom-right
        {2, 4, 6}  // diagonal top-right to bottom-left
    };
    
public:
    TicTacToeRules() = default;
    ~TicTacToeRules() override = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    TicTacToeRules(const TicTacToeRules&) = delete;
    TicTacToeRules& operator=(const TicTacToeRules&) = delete;
    
    /**
     * Check if there is a winner on the board
     * @return true if there is a winner, false otherwise
     */
    bool check_win() override {
        // Check if any player has won
        return check_winner(player1_positions) || check_winner(player2_positions);
    }
    
    /**
     * Add a position for player 1
     * @param position The position to add
     */
    void add_player1_position(int position) {
        player1_positions.push_back(position);
    }
    
    /**
     * Add a position for player 2
     * @param position The position to add
     */
    void add_player2_position(int position) {
        player2_positions.push_back(position);
    }
    
    /**
     * Clear all positions for both players
     */
    void reset() {
        player1_positions.clear();
        player2_positions.clear();
    }
    
private:
    /**
     * Check if a given set of positions contains a winning combination
     * @param positions The positions to check
     * @return true if a winning combination is found, false otherwise
     */
    bool check_winner(const std::vector<int>& positions) const {
        // If less than 3 moves, no win is possible
        if (positions.size() < 3) {
            return false;
        }
        
        // Check each winning combination
        for (const auto& combo : WINNING_COMBINATIONS) {
            // Count how many positions in this combo are owned by the player
            int count = 0;
            for (int pos : combo) {
                if (std::find(positions.begin(), positions.end(), pos) != positions.end()) {
                    count++;
                }
            }
            
            // If all three positions in a combo are owned by this player, they win
            if (count == 3) {
                return true;
            }
        }
        
        return false;
    }
};