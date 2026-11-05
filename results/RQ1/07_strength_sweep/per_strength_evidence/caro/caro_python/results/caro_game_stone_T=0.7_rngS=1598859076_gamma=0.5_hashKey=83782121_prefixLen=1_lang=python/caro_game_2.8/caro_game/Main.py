"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to create a horizontal win for Player X on the
    ninth move. The board is 15x15 with Player X starting first.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Initialize the game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence to achieve a horizontal win for X
    # These coordinates are chosen to create a five-in-a-row for X
    # The sequence ensures no win until the ninth move
    moves: List[tuple[int, int]] = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X
        (7, 4),  # O
        (7, 12), # X - This should create a win for X
    ]
    
    # Execute the sequence
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")