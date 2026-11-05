"""Pure rules for win detection in Caro games."""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(
    board: 'Board',
    row: int,
    col: int,
    player: 'Player'
) -> bool:
    """Detect if placing player at (row, col) creates a line of 5 or more stones.

    Checks all four principal directions: horizontal, vertical, diagonal-down-right,
    and diagonal-up-right. The check includes the newly placed stone.

    Args:
        board: The game board.
        row: Target row to place the stone.
        col: Target column to place the stone.
        player: Player who places the stone.

    Returns:
        True if a line of 5 or more stones is formed in any direction, False otherwise.
    """
    # Four directional offsets: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Counting the placed stone itself

        # Count in forward direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) 
            and board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col
        
        # Count in backward direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) 
            and board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col
        
        # If 5 or more stones in a line, game is won
        if count >= 5:
            return True
    
    return False