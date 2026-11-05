"""Pure rules implementation for the Caro game."""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions (horizontal, vertical,
    diagonal down-right, diagonal up-right) to detect if the newly placed stone
    completes a sequence of five or more stones in any of these lines.

    Args:
        board: The game board instance.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if a line of 5 or more stones exists in any of the four directions,
        False otherwise.

    Note:
        This function reads the board via get_cell and in_bounds exclusively.
        It makes no modifications to the board or any other game state.
    """
    # Define the four directional vectors: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]

    for delta_row, delta_col in directions:
        count = 1  # Count includes the newly placed stone at (row, col)

        # Count in positive direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col

        # Count in negative direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col

        if count >= 5:
            return True

    return False