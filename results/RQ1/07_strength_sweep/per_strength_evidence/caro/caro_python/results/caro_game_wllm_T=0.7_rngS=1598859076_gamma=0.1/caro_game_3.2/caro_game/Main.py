"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to create a horizontal win for Player X
    on the ninth move. The game state is returned after all moves are executed.

    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Create a new Caro game with default size (15x15) and X as first player
    game = CaroGame(first_player=Player.X)

    # Canonical nine-move sequence that results in a horizontal win for X
    # These coordinates represent a horizontal line of 5 stones for X
    moves: List[tuple[int, int]] = [
        (7, 3),  # X
        (8, 3),  # O
        (7, 4),  # X
        (8, 4),  # O
        (7, 5),  # X
        (8, 5),  # O
        (7, 6),  # X
        (8, 6),  # O
        (7, 7),  # X - This should result in a win for X
    ]

    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)

    # Return the final game state
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status
    print(f"Status: {final_game.status().value}")