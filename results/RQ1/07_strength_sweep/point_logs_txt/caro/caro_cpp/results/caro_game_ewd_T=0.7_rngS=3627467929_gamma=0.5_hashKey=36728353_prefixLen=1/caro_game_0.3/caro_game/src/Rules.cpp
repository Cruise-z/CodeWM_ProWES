#include "Rules.h"
#include <vector>
#include <algorithm>

class Rules {
private:
    std::vector<int> player1_marks;
    std::vector<int> player2_marks;

public:
    // Check if there is a winner
    bool check_win() const {
        // Check if player1 has won
        if (check_winner(player1_marks)) {
            return true;
        }
        
        // Check if player2 has won
        if (check_winner(player2_marks)) {
            return true;
        }
        
        return false;
    }
    
    // Add a mark for player1
    void add_player1_mark(int position) {
        player1_marks.push_back(position);
    }
    
    // Add a mark for player2
    void add_player2_mark(int position) {
        player2_marks.push_back(position);
    }
    
    // Clear all marks
    void clear_marks() {
        player1_marks.clear();
        player2_marks.clear();
    }

private:
    // Helper function to check if a player has won
    bool check_winner(const std::vector<int>& marks) const {
        // Define winning combinations (rows, columns, diagonals)
        const std::vector<std::vector<int>> winning_combinations = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8},  // Rows
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8},  // Columns
            {0, 4, 8}, {2, 4, 6}              // Diagonals
        };
        
        // Sort marks for easier comparison
        std::vector<int> sorted_marks = marks;
        std::sort(sorted_marks.begin(), sorted_marks.end());
        
        // Check each winning combination
        for (const auto& combo : winning_combinations) {
            bool found = true;
            for (int pos : combo) {
                if (std::find(sorted_marks.begin(), sorted_marks.end(), pos) == sorted_marks.end()) {
                    found = false;
                    break;
                }
            }
            if (found) {
                return true;
            }
        }
        
        return false;
    }
};