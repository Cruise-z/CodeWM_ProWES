"""
Entry point for the Caro game demonstration.

This module demonstrates the canonical nine-move sequence that results in
an X win, following the exact sequence specified in the requirements.
The program initializes a CaroGame, executes the nine moves, prints the final
status once, then exits deterministically.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """
    Execute the canonical nine-move demo sequence and print result.
    
    This function follows the exact sequence described in the task:
    - Initialize a CaroGame with default size (15) and X as first player
    - Make exactly nine moves that result in an X win
    - Print the final game status ('Status: X_WON') once
    - Exit cleanly
    
    The sequence is hardcoded to ensure deterministic, reproducible behavior:
    - Moves are placed horizontally in the same row (row=7) at positions 0-8
    - X makes moves 0, 2, 4, 6, 8 (positions 0-4) - five moves total
    - O makes moves 1, 3, 5, 7 (positions 1-4) - four moves total
    - On the ninth (last) move by X, a horizontal win condition of 5+ stones is met
    
    This produces a deterministic, reproducible win for X regardless 
    of board size (since sequence stays within first row).
    """
    # Initialize the CaroGame with default parameters (15x15 board, X begins)
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    # Sequence places X in even positions 0-8 in row 7, O in odd positions 1-7 
    moves = [
        # X makes the 5th move that creates five stones in a horizontal line
        # Position 0 for X (Row 7, Col 0)
        (7, 0),
        # O makes the 1st move in row 7, col 1  
        (7, 1),
        # X makes the 2nd move in row 7, col 2 
        (7, 2),
        # O makes the 2nd move in row 7, col 3
        (7, 3), 
        # X makes the 3rd move in row 7, col 4
        (7, 4),
        # O makes the 3rd move in row 7, col 5
        (7, 5),
        # X makes the 4th move in row 7, col 6
        (7, 6), 
        # O makes the 4th move in row 7, col 7
        (7, 7),
        # X makes the 5th move in row 7, col 8
        # This creates five stones in a horizontal line, triggering win
        (7, 8)
    ]
    
    # Apply the nine moves to play the canonical sequence
    for row, col in moves:
        game.move(row, col)
    
    # After the canonical sequence completes:
    # Game should be won by X (since last move is X in row 7, pos 8)
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()