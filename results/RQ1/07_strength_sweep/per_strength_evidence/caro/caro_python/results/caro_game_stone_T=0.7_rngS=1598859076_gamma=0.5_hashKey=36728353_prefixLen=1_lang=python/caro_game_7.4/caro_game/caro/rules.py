"""Pure rules implementation for the Caro game.

This module contains pure functions that define the win condition for the Caro game.
"""

from typing import List, Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions (horizontal, vertical,
    diagonal down-right, diagonal up-right) to determine if the newly placed
    stone contributes to a winning line (5 or more stones in a row).

    Args:
        board: The Board instance containing current game state.
        row: The row coordinate of the newly placed stone.
        col: The column coordinate of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if a line of 5 or more stones exists in any of the 4 directions,
        False otherwise.

    Precondition:
        The (row, col) position is already occupied by the player.
        This function is called immediately after a successful placement.
    """

    def _count_direction(
        row_step: int, 
        col_step: int
    ) -> int:
        """Count consecutive stones in one direction including the placed stone.

        Args:
            row_step: Direction step for rows (-1, 0, or 1).
            col_step: Direction step for columns (-1, 0, or 1).

        Returns:
            Number of consecutive stones in this direction (at least 1 for the placed stone).
        """
        count = 1  # Count the placed stone itself
        current_row, current_col = row + row_step, col + col_step
        
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row += row_step
            current_col += col_step
        
        return count

    # Define the 4 primary axes (right, down, down-right, down-left)
    directions: List[Tuple[int, int]] = [
        (0, 1),  # Horizontal right
        (1, 0),  # Vertical down
        (1, 1),  # Diagonal down-right
        (1, -1), # Diagonal down-left
    ]

    # Iterate through each direction and see if we have 5 or more
    for delta_row, delta_col in directions:
        forward_count = _count_direction(delta_row, delta_col)
        reverse_count = _count_direction(-delta_row, -delta_col)
        # Subtract 1 because forward and reverse count the placed stone twice
        total_count = forward_count + reverse_count - 1
        
        if total_count >= 5:
            return True
    
    return False