"""Pure rules for the Caro game."""

from typing import List

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions from the given position:
    horizontal, vertical, diagonal down-right, and diagonal up-right.
    It counts consecutive stones including the newly placed one.

    Args:
        board: The game board instance.
        row: The row index of the position being checked.
        col: The column index of the position being checked.
        player: The player whose stone is being placed.

    Returns:
        True if there are 5 or more stones in a line from the placed position,
        False otherwise. The count includes the placed stone itself.

    Note:
        The board must be large enough to support the checks in all directions.
        The placement coordinates must be valid and the cell must be empty.
        The board's get_cell method is used to inspect cells, which handles boundary checks.
    """
    # Define the four directions to check: horizontal, vertical, diagonal down-right, diagonal up-right
    directions: List[tuple[int, int]] = [(0, 1), (1, 0), (1, 1), (-1, 1)]

    # For each direction, count consecutive stones in that direction
    for delta_row, delta_col in directions:
        count = 1  # Count the placed stone itself

        # Check in the positive direction
        current_row, current_col = row + delta_row, col + delta_col
        while (
            board.in_bounds(current_row, current_col)
            and board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row += delta_row
            current_col += delta_col

        # Check in the negative direction
        current_row, current_col = row - delta_row, col - delta_col
        while (
            board.in_bounds(current_row, current_col)
            and board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row -= delta_row
            current_col -= delta_col

        # If we found five or more stones in a line, return True
        if count >= 5:
            return True

    return False