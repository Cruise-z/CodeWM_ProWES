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
    # Initialize the game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal win
    # These coordinates are chosen to create a horizontal line of 5 X's
    # The sequence ensures no win until the 9th move
    moves = [
        (7, 7),  # X places first stone
        (7, 6),  # O places second stone
        (7, 8),  # X places third stone
        (7, 5),  # O places fourth stone
        (7, 9),  # X places fifth stone
        (7, 4),  # O places sixth stone
        (7, 10), # X places seventh stone
        (7, 3),  # O places eighth stone
        (7, 11), # X places ninth stone - should create a horizontal win
    ]
    
    # Execute the sequence
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the demo and print the final game status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")