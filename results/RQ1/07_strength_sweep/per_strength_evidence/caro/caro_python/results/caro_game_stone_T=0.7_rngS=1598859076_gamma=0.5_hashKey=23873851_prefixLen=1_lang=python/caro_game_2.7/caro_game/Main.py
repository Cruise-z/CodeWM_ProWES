"""Entry point for the Caro game demonstration.

This module executes the canonical nine-move sequence to demonstrate
a horizontal win by Player X, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.

    Returns:
        The final game state after executing all moves.
    """
    # Initialize game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal X win
    # Positions: (row, col) for each move
    moves = [
        (7, 3),  # X move 1
        (7, 4),  # O move 1
        (7, 5),  # X move 2
        (7, 6),  # O move 2
        (7, 7),  # X move 3
        (7, 8),  # O move 3
        (7, 9),  # X move 4
        (7, 10), # O move 4
        (7, 11), # X move 5 - completes 5-in-a-row
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get final game state
    final_game = run_demo()
    
    # Print the final game status
    print(f"Status: {final_game.status().value}")