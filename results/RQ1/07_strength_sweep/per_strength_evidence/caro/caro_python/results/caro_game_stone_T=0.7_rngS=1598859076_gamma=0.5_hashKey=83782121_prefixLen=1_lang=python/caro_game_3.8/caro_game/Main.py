"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Any

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    This function performs the exact sequence of moves needed to achieve
    a horizontal win for Player X on the ninth move, then returns the
    resulting game state.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Initialize the game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal win by X
    # These coordinates are chosen to create a horizontal line of 5 X's
    # The sequence ensures no win until the 9th move
    moves = [
        (7, 7),  # X move 1
        (7, 6),  # O move 1
        (7, 8),  # X move 2
        (7, 5),  # O move 2
        (7, 9),  # X move 3
        (7, 4),  # O move 3
        (7, 10), # X move 4
        (7, 3),  # O move 4
        (7, 11), # X move 5 - this should create a horizontal win
    ]
    
    # Apply each move in sequence
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Execute the demo and capture the final game state
    final_game = run_demo()
    
    # Print the status once as required
    print(f"Status: {final_game.status().value}")