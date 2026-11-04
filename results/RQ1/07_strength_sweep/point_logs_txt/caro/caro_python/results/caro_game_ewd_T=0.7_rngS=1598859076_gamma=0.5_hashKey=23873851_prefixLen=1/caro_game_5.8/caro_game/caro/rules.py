"""Pure rules for win detection in Caro game."""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(board: 'Board', row: int, col: int, player: 'Player') -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.
    
    Checks all four principal directions: horizontal, vertical, diagonal-down-right,
    and diagonal-up-right. Counts the newly placed stone in addition to existing
    stones in each direction.

    Args:
        board: The game board to analyze
        row: Target row position where the stone was placed
        col: Target column position where the stone was placed
        player: Player who placed the stone at (row, col)

    Returns:
        True if a line of 5 or more stones exists through (row, col), False otherwise
    
    Pre-condition:
        The cell at (row, col) is assumed to already contain the player stone.
        The board is guaranteed to have valid dimensions and the position is within bounds.
    """
    # Four directional offsets: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for dr, dc in directions:
        count = 1  # Count the newly placed stone itself
        
        # Check forward direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
        
        # Check backward direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
        
        # If there are 5 or more stones in this line, we found a win
        if count >= 5:
            return True
    
    return False