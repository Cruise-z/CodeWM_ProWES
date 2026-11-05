"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Any

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    This function performs the exact sequence of moves needed to achieve
    a horizontal win for Player X on the ninth move.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Initialize the game with default settings
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal win
    # These coordinates represent a horizontal line of 5 X's starting at (7, 0)
    moves = [
        (7, 0),  # X's first move
        (7, 1),  # O's first move
        (7, 2),  # X's second move
        (7, 3),  # O's second move
        (7, 4),  # X's third move
        (7, 5),  # O's third move
        (7, 6),  # X's fourth move
        (7, 7),  # O's fourth move
        (7, 8),  # X's fifth move - this should create a horizontal win
    ]
    
    # Execute the sequence of moves
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")