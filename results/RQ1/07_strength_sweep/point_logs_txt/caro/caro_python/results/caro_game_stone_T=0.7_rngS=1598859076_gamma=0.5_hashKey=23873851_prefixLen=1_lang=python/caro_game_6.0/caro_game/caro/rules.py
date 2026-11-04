"""Pure rules for win detection in the Caro game."""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(board: "Board", row: int, col: int, player: "Player") -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    Checks all four principal directions:
    - Horizontal (0, 1)
    - Vertical (1, 0)
    - Diagonal down-right (1, 1)
    - Diagonal up-right (-1, 1)

    The placed stone is counted in the line length.

    Args:
        board: The game board to analyze.
        row: The row position where the stone is being placed.
        col: The column position where the stone is being placed.
        player: The player whose stone is being placed.

    Returns:
        True if a line of 5 or more stones is formed in any direction,
        False otherwise.
    """
    # Four directional unit vectors: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone itself
        
        # Check in the positive direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col
        
        # Check in the negative direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col
        
        if count >= 5:
            return True
    
    return False