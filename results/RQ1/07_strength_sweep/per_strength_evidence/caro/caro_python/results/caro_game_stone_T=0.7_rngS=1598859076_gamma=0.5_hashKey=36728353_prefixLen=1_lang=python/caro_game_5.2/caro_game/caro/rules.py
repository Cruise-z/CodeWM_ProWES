"""Pure rules implementation for the Caro game.

This module contains the logic for determining if a move results in a win
according to Caro game rules. The implementation is purely functional and
does not have side effects or state dependencies.
"""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function examines the board in four primary directions:
    - Horizontal (right)
    - Vertical (down)
    - Diagonal down-right
    - Diagonal up-right

    Args:
        board: The Board instance containing the current game state.
        row: The row coordinate of the newly placed stone.
        col: The column coordinate of the newly placed stone.
        player: The player who placed the stone at (row, col).

    Returns:
        True if the placement results in a winning line (5 or more stones),
        False otherwise.

    Note:
        This function relies only on board.get_cell and board.in_bounds
        for queries and does not perform any mutations.
    """
    # Define the four directional vectors: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]

    for dx, dy in directions:
        count = 1  # Count the newly placed stone itself

        # Count in positive direction
        r, c = row + dx, col + dy
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dx
            c += dy

        # Count in negative direction
        r, c = row - dx, col - dy
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dx
            c -= dy

        if count >= 5:
            return True

    return False