#include "Rules.h"
#include <vector>
#include <algorithm>

class Rules {
private:
    std::vector<int> player1_marks;
    std::vector<int> player2_marks;
    
    // Helper function to check if a player has won
    bool check_winner(const std::vector<int>& marks) const {
        // Define winning combinations for a 3x3 grid (positions 0-8)
        const std::vector<std::vector<int>> winning_combinations = {
            {0, 1, 2}, // top row
            {3, 4, 5}, // middle row
            {6, 7, 8}, // bottom row
            {0, 3, 6}, // left column
            {1, 4, 7}, // middle column
            {2, 5, 8}, // right column
            {0, 4, 8}, // diagonal
            {2, 4, 6}  // anti-diagonal
        };
        
        // Check each winning combination
        for (const auto& combo : winning_combinations) {
            int count = 0;
            for (int pos : combo) {
                if (std::find(marks.begin(), marks.end(), pos) != marks.end()) {
                    count++;
                }
            }
            if (count == 3) {
                return true;
            }
        }
        return false;
    }

public:
    // Place a mark for player 1 at the specified position
    void player1_place_mark(int position) {
        player1_marks.push_back(position);
    }
    
    // Place a mark for player 2 at the specified position
    void player2_place_mark(int position) {
        player2_marks.push_back(position);
    }
    
    // Check if player 1 has won
    bool player1_has_won() const {
        return check_winner(player1_marks);
    }
    
    // Check if player 2 has won
    bool player2_has_won() const {
        return check_winner(player2_marks);
    }
    
    // Check if there is a winner (any player)
    bool check_win() const {
        return player1_has_won() || player2_has_won();
    }
    
    // Reset the game state
    void reset() {
        player1_marks.clear();
        player2_marks.clear();
    }
};