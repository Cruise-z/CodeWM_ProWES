"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to create a horizontal win for Player X
    on the ninth move. The game state is returned after all moves are processed.

    Returns:
        The final CaroGame instance after executing the nine moves.
    """
    # Construct a new game with default size (15) and X as first player
    game = CaroGame(size=15, first_player=Player.X)

    # Define the canonical nine-move sequence that results in a horizontal win for X
    # These coordinates are chosen to place X stones horizontally in the center of the board
    moves: List[tuple[int, int]] = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - completes five in a row horizontally, wins
    ]

    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().value}")