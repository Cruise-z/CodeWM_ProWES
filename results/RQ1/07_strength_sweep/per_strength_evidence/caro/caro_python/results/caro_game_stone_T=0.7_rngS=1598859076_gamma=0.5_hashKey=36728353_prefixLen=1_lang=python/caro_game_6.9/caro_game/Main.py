"""Demonstration script for the Caro game using the canonical nine-move sequence.

This module constructs a CaroGame with a 15x15 board and X as the starting player,
then plays exactly nine moves to form a horizontal winning sequence for X.
Afterwards, it outputs the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Run the canonical nine-move demo and return the resulting game state.

    Executes the sequence of moves leading to an X win in a horizontal line:
    - Moves 1-4: Player X places stones at (7,3), (7,4), (7,5), (7,6)
    - Moves 5-7: Player O blocks at (7,7), (7,2), (7,1)
    - Moves 8-9: Player X places stones at (7,0) and (7,8) to form 5-in-a-row

    Returns:
        CaroGame: Final game object after completing all 9 moves.
    """
    # Create the CaroGame with the standard 15x15 board and X as the starting player
    game = CaroGame(size=15, first_player=Player.X)

    # Execute the precise nine-move sequence to trigger X win
    moves = [
        (7, 3), (7, 7), (7, 4), (7, 2), (7, 5),
        (7, 1), (7, 6), (7, 0), (7, 8)
    ]

    for row, col in moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    # Run the demo and print out the ending status
    result_game = run_demo()
    print(f"Status: {result_game.status().value}")