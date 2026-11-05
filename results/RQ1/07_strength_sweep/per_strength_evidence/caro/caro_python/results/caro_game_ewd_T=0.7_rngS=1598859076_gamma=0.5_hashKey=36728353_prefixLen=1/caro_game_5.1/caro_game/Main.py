"""Entry point for the Caro game demo.

Executes the canonical nine-move sequence to demonstrate a horizontal win
by player X, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Run the canonical nine-move demo.

    Executes exactly nine moves in a horizontal line by X, ending in a win
    on the ninth move. Returns the final game state.
    """
    # Initialize game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)

    # Execute the canonical nine-move horizontal win sequence:
    # Moves 1-8: X places stones horizontally in row 7 (columns 3-10)
    # Move 9: X wins by placing at row 7, col 11
    #
    # Positioning for a horizontal win:
    # - Row 7 (0-based) is chosen for the winning row (center of 15x15 board)
    # - Columns 3 to 11 (inclusive) are used for placing first 9 X stones:
    #   - Columns 3,4,5,6,7 -> 5 stones (before the win)
    #   - Col 8,9 -> 2 additional stones (continuation)
    #   - Col 10,11 -> 2 additional positions (to achieve win)
    #
    # So we have:
    # [3,4,5,6] = 4, [7] = 1 (to get 5 total for a horizontal win)
    #
    # But let's recheck: we want exactly horizontal win on 9th move.
    #
    # Let's plan moves to get 5 stones in a horizontal line:
    # Horizontal win needs at least 5 stones connected
    #
    # We place 9 X stones on same row (7) to guarantee win:
    #  X X X X X X X X X
    #  ^ ^ ^ ^ ^ ^ ^ ^ ^ 
    #  3 4 5 6 7 8 9 10 11
    #
    # So we actually go:
    # [7,3],[7,4],[7,5],[7,6],[7,7],[7,8],[7,9],[7,10],[7,11]
    moves = [
        (7, 3),  # First stone: column 3
        (7, 4),  # Second stone: column 4
        (7, 5),  # Third stone: column 5
        (7, 6),  # Fourth stone: column 6
        (7, 7),  # Fifth stone: column 7 (start the win)
        (7, 8),  # Sixth stone: column 8
        (7, 9),  # Seventh stone: column 9
        (7, 10), # Eighth stone: column 10
        (7, 11), # Ninth stone: column 11 (wins)
    ]

    for row, col in moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")