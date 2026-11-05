"""Pure rules engine for Caro game winning conditions.

This module implements the win detection logic as defined in the
core domain. The function has_five_or_more() checks if a recently
played move creates a winning sequence of five or more stones.

Functions:
    has_five_or_more: Determine if a given move creates a winning sequence of 5 or more stones.

"""

from typing import Optional, Tuple
from caro.board import Board
from caro.types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if the most recent move creates a sequence of 5 or more stones.

    This function examines all four primary cardinal/secondary diagonals
    from the specified coordinate to determine whether placing player
    at row, col results in an unbroken series of 5 or more stones.

    Args:
        board (Board) - Gameboard state
        row (int) - Row index (0-based) to check from.
        col (int) - Col index (0-based) to check from.
        player (Player) - Current player who placed stone at row, col.

    Returns:
        boolean - True if a sequence of 5 or more stones exists
                  horizontally/vertically/diagonal in one of the
                  four primary direction checks.
    """

    directions = [
        (-1, -1),  # Top-Left Diagonally
        (-1, +1),  # Top-Right Diagonally
        (-0, -0) + (0  or+1),  (1  or+1))  (# Left-to-Righthorizontal
         (+1  or+1), (+0  or+1))  (# Up-to-downvertical
    ]