"""
Win detection rules for the CaroGame.

This module provides the primary game rule for determining if a player has 
won by creating a continuousline of at least five stones in any direction.

It is pure and side effect free, depending only on the board and move details.
"""

from ._board import Board
from .types import Player


def has_five_or_more(
    board: Board, row: int, col: int, player: Player
) -> bool:
    """
    Determine if placing a stone of the specified player at the specified position
    results in a continuous line of at least five stones in any direction.

    This includes all four principal directions:
      - Horizontal (0, 1)
      - Vertical (1, 0)
      - Diagonal down right (1, 1)
      - Diagonal up right (-1, 1)

    A stone counts in its own line, so a single stone is counted as a 1-stone
    continuous sequence.

    This method is pure and side effect-free.

    Arguments:
        board: The board to evaluate.
        row: The zero-based row index of the cell where a stone was placed.
        col: The zero-based column index of the cell where a stone was placed.
        player: The player whose stone is being placed.

    Return:
        True if at least five stones in a continuous sequence exist in
          any principal direction, Falseotherwise.
        If called with invalid coordinates or a non-matching player, behavior
          is undefined (as the caller is responsible for all validity checks).
    """
    if not board.in_bounds(row, col):
        raise ValueError("Coordinates are outside the board")

    if board.get_cell(row, col) != player:
        raise ValueError("The cell should already hold a stone of the specified player")


    directions = [
        (0, 1),   # Horizontal (left-to-right)
        (1, 0),   # Vertical (top-to-bottom)
        (1, 1),   # Down-right diagonal
        (-1, 1),  # Up-right diagonal
    ]

    for dr, dc in directions:
        # Count in the forward direction
        count = 1  # Count the new stone
        current_row, current_col = row + dr, col + dc
        while (
                board.in_bounds(current_row, current_col)
                and board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row += dr
            current_col += dc

        # Count in the backward direction
        current_row, current_col = row - dr, col - dc
        while (
                board.in_bounds(current_row, current_col)
                and board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row -= dr
            current_col -= dc

        # If we found at least 5 stones in a continuous sequence
        if count >= 5:
            return True

    return False