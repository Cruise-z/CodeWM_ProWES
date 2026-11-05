"""Pure rule implementations for the Caro game.

This module provides the core win detection logic without side effects.
"""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a win condition.

    A win is defined as five or more consecutively positioned stones
    in a straight line (horizontal, vertical, or diagonal).

    This is a pure function, meaning it should not mutate any game
    state and depends entirely on the given board, player, and position.

    Args:
        board: The current board to examine.
        row: The row coordinate where the stone is to be placed.
        col: The column coordinate where the stone is to be placed.
        player: The player placing the stone.

    Returns:
        True if a win condition exists after placing the stone, False otherwise.

    Note:
        The function checks four directional vectors:
            - horizontal: (0, 1)
            - vertical: (1, 0)
            - diagonal-down-right: (1, 1)
            - diagonal-up-right: (-1, 1)
    """

    def _count_in_direction(dr: int, dc: int) -> int:
        """
        Helper that counts consecutive same-stone lines in a single direction.

        Counts stones in the specified delta-row / delta-col vector from the
        placed (r, c) position, including the stone at (r, c) if it was placed there.

        Does not validate bounds, as it should only receive valid deltas and start positions.
        """
        count = 0
        r, c = row, col
        while True:
            if not board.in_bounds(r, c) or board.get_cell(r, c) != player:
                break
            count += 1
            r += dr
            c += dc
        return count

    def _count_line_back_forward(
        dr: int, 
        dc: int
    ) -> int:
        """
        Counts total consecutive pieces in a bidirectional direction.

        Counts forward and backwards from the placed (r, c) position,
        ensuring we don’t double count the center stone.
        """
        forward_count = _count_in_direction(dr, dc)
        
        # Backward direction is opposite of forward
        dr_backward = -dr
        dc_backward = -dc
        backward_count = _count_in_direction(dr_backward, dc_backward)
        
        return backward_count + forward_count - 1  # Subtract 1 to avoid counting the center stone twice
        
    if _count_line_back_forward(0, 1) >= 5:  # Horizontal
        return True
    if _count_line_back_forward(1, 0) >= 5:  # Vertical
        return True
    if _count_line_back_forward(1, 1) >= 5:  # Diagonal Down-Right
        return True
    if _count_line_back_forward(-1, 1) >= 5:  # Diagonal Up-Right
        return True
    
    return False