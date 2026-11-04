"""
Entry point for the Caro game demonstrating the canonical nine-move sequence.

This module constructs a CaroGame instance, executes exactly nine moves
to produce a horizontal win for Player X, prints the final status, and exits.
No loops beyond the fixed sequence, no input, no randomness.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demonstration sequence.

    Returns:
        A CaroGame instance with X winning via a horizontal line on the ninth move.
    """
    # Construct game with default 15x15 board, X starting
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence:
    # Moves 1-8: X places stones horizontally
    # Move 9: X wins with a fifth stone completing the line
    moves = [
        (7, 6), (7, 7), (7, 5), (7, 8), 
        (7, 4), (7, 9), (7, 3), (7, 10), 
        (7, 2)  # This final move completes a line of 5 for X
    ]

    # Play the moves sequentially
    for row, col in moves:
        game.move(row, col)

    # The game should now be in X_WON status
    return game


if __name__ == "__main__":
    # Run the demonstration and obtain final state
    demo_game = run_demo()
    
    # Print the final status as specified
    print(f"Status: {demo_game.status().value}")