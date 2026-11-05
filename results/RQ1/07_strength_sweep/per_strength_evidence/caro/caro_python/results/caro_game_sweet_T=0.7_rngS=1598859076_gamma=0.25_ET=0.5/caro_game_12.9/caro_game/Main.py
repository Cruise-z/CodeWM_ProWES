""" entry_point for the Caro game demonstrating the canonical nine-move sequence."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demonstration sequence that results in an X win.

    Executes moves designed to create a horizontal line of exactly five X stones at
    the centre of the board on the ninth move.

    Returns:
        The final state of the game after execution of all.moves.  Game is in X_WON状态.
    """
    # Construct new game with standard 15x15 board;
    # X goes first, which corresponds to first player for the demo.
    game = CaroGame(size=15, first_player=Player.X)

    # Hardcoded canonical sequence: plays 9 moves resulting in X win horizontally
    # This exact sequence is chosen to create a line of 5 X marks in a row at the centre
    # of the board on the very last move, which makes the game state become X_WON immediately
    demo_moves = [
        (7, 7),  # X
        (7, 6),  # O
        (7, 8),  # X
        (7, 5),  # O
        (7, 9),  # X
        (7, 4),  # O
        (7, 10), # X
        (7, 3),  # O
        (7, 11), # X - Creates a winning streak of 5 in a line horizontally
    ]

    for row, col in demo_moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    demo_game = run_demo()
    print(f"Status: {demo_game.status().value}")