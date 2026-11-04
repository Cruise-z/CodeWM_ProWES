"""
Entry point for the Caro (Gomoku) game demonstration.

This script executes the canonical nine-move sequence that results in
an X win, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """
    Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is hardcoded to achieve a horizontal win for X on the ninth move.
    This simulates a deterministic, reproducible demo without user interaction.
    
    Returns:
        CaroGame: The game instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X starting
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    # These coordinates are chosen to create a horizontal line of 5 X's
    moves = [
        (7, 6),  # X move 1
        (7, 5),  # O move 1
        (7, 7),  # X move 2
        (7, 4),  # O move 2
        (7, 8),  # X move 3
        (7, 3),  # O move 3
        (7, 9),  # X move 4
        (7, 2),  # O move 4
        (7, 10)  # X move 5 - completes the win
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")