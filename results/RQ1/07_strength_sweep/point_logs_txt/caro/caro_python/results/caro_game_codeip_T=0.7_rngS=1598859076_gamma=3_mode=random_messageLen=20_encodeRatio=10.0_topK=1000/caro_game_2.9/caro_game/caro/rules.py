"""Pure win detection rules for the Caro game."""

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    Checks all four principal directions:
    - Horizontal (0, 1)
    - Vertical (1, 0)
    - Diagonal down-right (1, 1)
    - Diagonal up-right (-1, 1)

    Args:
        board: The board object to check.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if there are five or more consecutive stones of the same player
        in any of the four directions; False otherwise.
    """
    # Directions: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]

    for delta_row, delta_col in directions:
        count = 1  # Include the newly placed stone

        # Check positive direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c)
            and board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col

        # Check negative direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c)
            and board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col

        if count >= 5:
            return True

    return False