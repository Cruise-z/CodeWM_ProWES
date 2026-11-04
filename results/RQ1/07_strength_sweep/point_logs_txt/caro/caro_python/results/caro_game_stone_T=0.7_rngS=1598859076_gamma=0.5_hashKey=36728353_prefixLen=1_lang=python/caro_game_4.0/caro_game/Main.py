"""Entry point for the Caro game demo.

Executes the canonical nine-move sequence to demonstrate a horizontal win,
then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Run the canonical nine-move demo and return the final game state.

    The sequence plays as follows:
    - Player X starts at (7, 3) through (7, 7)
    - Player O responds at (7, 2) and (7, 8)
    - Result: X wins horizontally on the ninth move

    Returns:
        The CaroGame instance in its final state after the demo.
    """
    # Create a new game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)

    # Execute the canonical nine-move sequence
    moves = [
        (7, 3),  # X
        (7, 2),  # O
        (7, 4),  # X
        (7, 8),  # O
        (7, 5),  # X
        (7, 9),  # O
        (7, 6),  # X
        (7, 10), # O
        (7, 7),  # X - wins!
    ]

    for row, col in moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    # Run the demo and print the outcome
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")