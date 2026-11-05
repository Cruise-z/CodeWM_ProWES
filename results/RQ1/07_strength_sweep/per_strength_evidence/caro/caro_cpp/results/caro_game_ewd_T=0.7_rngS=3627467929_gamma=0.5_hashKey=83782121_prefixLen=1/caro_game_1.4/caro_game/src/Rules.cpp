#include "Rules.h"
#include "Player.h"
#include <vector>
#include <algorithm>

/**
 * Concrete implementation of the Rules class for Tic Tac Toe
 * This class handles the game rules logic including win detection
 */
class ConcreteRules : public Rules {
private:
    // Store the marks placed by each player
    std::vector<int> player1_marks;
    std::vector<int> player2_marks;
    
    // Define winning combinations for a 3x3 board (0-8)
    static constexpr std::array<std::array<int, 3>, 8> WINNING_COMBINATIONS = {{
        {{0, 1, 2}},  // Top row
        {{3, 4, 5}},  // Middle row
        {{6, 7, 8}},  // Bottom row
        {{0, 3, 6}},  // Left column
        {{1, 4, 7}},  // Middle column
        {{2, 5, 8}},  // Right column
        {{0, 4, 8}},  // Diagonal from top-left to bottom-right
        {{2, 4, 6}}   // Diagonal from top-right to bottom-left
    }};
    
public:
    ConcreteRules() = default;
    ~ConcreteRules() override = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    ConcreteRules(const ConcreteRules&) = delete;
    ConcreteRules& operator=(const ConcreteRules&) = delete;
    
    /**
     * Check if there is a winner on the board
     * @return true if there is a winner, false otherwise
     */
    bool check_win() override {
        // Check if any player has won
        return check_winner(player1_marks) || check_winner(player2_marks);
    }
    
    /**
     * Add a mark for player 1
     * @param position The position where the mark should be placed
     */
    void add_player1_mark(int position) {
        player1_marks.push_back(position);
    }
    
    /**
     * Add a mark for player 2
     * @param position The position where the mark should be placed
     */
    void add_player2_mark(int position) {
        player2_marks.push_back(position);
    }
    
    /**
     * Clear all marks from both players
     */
    void clear_marks() {
        player1_marks.clear();
        player2_marks.clear();
    }
    
private:
    /**
     * Check if a player has won with their current marks
     * @param marks The marks placed by a player
     * @return true if the player has won, false otherwise
     */
    bool check_winner(const std::vector<int>& marks) const {
        // If a player hasn't made enough moves to win, they can't have won
        if (marks.size() < 3) {
            return false;
        }
        
        // Check each winning combination
        for (const auto& combo : WINNING_COMBINATIONS) {
            // Count how many of the player's marks are in this combination
            int count = 0;
            for (int pos : combo) {
                if (std::find(marks.begin(), marks.end(), pos) != marks.end()) {
                    count++;
                }
            }
            
            // If all three positions in this combination are marked by the player, they win
            if (count == 3) {
                return true;
            }
        }
        
        return false;
    }
};