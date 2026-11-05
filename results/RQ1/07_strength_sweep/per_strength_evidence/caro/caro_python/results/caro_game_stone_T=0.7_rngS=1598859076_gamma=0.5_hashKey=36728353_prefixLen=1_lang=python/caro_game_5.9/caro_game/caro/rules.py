"""Pure rules implementation for Caro game win detection.

This module contains the logic for determining if a move creates a winning
condition in the Caro game. The rule is that a player wins by having
five or more stones in a row horizontally, vertically, or diagonally.
"""

from typing import List, Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a winning line.

    A win is declared when there are five or more stones in a row
    in any of the four cardinal directions: horizontal, vertical,
    and two diagonals.

    Args:
        board: The Board instance containing current game state.
        row: The row coordinate of the newly placed stone.
        col: The column coordinate of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if the player has five or more stones in a row through
        the newly placed stone in any of the four primary directions,
        False otherwise.

    This function examines four directional lines:
        - Horizontal (0, 1)
        - Vertical (1, 0)
        - Diagonal Down-Right (1, 1)
        - Diagonal Up-Right (-1, 1)

    Each direction is checked for continuity of the player's stones.
    Count includes the newly placed stone at (row, col).
    """

    def _count_direction(
        dr: int, dc: int, max_len: int
    ) -> int:
        """
        Count consecutive stones of the same player in one direction.

        Args:
            dr: Direction change in rows (0, 1, or -1).
            dc: Direction change in columns (0, 1, or -1).
            max_len: Upper bound for count to optimize early termination.

        Returns:
            Number of consecutive stones (including current stone)
            in this direction.
        """
        count = 0
        r, c = row, col
        while (
            count < max_len
            and board.in_bounds(r, c)
            and board.get_cell(r, c) == player
        ):
            count += 1
            r += dr
            c += dc
        return count

    # Define the four primary direction vectors
    directions: List[Tuple[int, int]] = [(0, 1), (1, 0), (1, 1), (-1, 1)]

    for dr, dc in directions:
        # Count in positive and negative directions
        forward_count = _count_direction(dr, dc, 5)
        reverse_count = _count_direction(-dr, -dc, 5)
        # Subtract 1 to exclude double-counting the current stone
        total_count = forward_count + reverse_count - 1
        if total_count >= 5:
            return True

    return False