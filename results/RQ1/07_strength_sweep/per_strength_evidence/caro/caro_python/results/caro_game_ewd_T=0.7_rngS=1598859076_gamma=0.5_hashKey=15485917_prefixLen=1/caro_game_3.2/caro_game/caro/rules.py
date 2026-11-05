"""Pure rules for determining win conditions in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function examines the four principal directions: horizontal,
    vertical, and two diagonals, counting the number of consecutive
    stones including the newly placed one.

    Args:
        board: The game board to evaluate.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if a line of five or more stones exists in any direction,
        False otherwise.

    Note:
        The function assumes the placement at (row, col) is valid
        (i.e., the cell is empty and within bounds). It only checks
        for five or more stones in a continuous line, including the
        stone placed at (row, col).
    """
    # Define the four directional vectors: right, down, down-right, down-left
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (1, -1),  # Diagonal down-left
    )

    for dr, dc in directions:
        count = 1  # Start counting with the newly placed stone

        # Check positive direction (forward)
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc

        # Check negative direction (backward)
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc

        # If we found 5 or more stones in a line, we have a win
        if count >= 5:
            return True

    return False