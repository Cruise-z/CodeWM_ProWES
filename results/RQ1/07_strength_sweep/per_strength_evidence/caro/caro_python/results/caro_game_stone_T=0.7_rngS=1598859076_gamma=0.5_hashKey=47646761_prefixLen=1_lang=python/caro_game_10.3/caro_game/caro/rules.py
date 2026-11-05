"""
Win detection rule for the CaroGame.

This module contains the pure function has_five_or_more which checks
if placing a player at a specific position creates five or more
contiguous stones in any of the four principal directions.
"""

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """
    Determine if placing the specified player at the specified position
    results in a winning configuration ( five or more contiguous stones).

    This check considers four principal directional lines:
      - Horizontal (0, 1)
      - Vertical (1, 0)
      - Diagonal down right (1, 1)
      - Diagonal up right (-1, 1)

    A win is defined as having at least 5 stones in a continuous sequence,
    including the most recently placed one.

    This is implemented as a pure function with side-effects-free logic.
    Its inputs consist solely from what is passed in and what is accessible
    through the board interface.

    Examples:
        >>> from.caro.types import Player
        >>> from.caro.board import Board
        >>> board = Board(15)
        >>> board.set_cell(0, 0, Player.X)
        >>> board.set_cell(0, 1, Player.X)
        >>> board.set_cell(0, 2, Player.X)
        >>> board.set_cell(0, 3, Player.X)
        >>> board.set_cell(0, 4, Player.X)
        >>> has_five_or_more(board, 0, 4, Player.X)
        True

        >>> board.set_cell(0, 5, Player.X)
        >>> has_five_or_more(board, 0, 5, Player.X)
        True

        >>> board.set_cell(0, 6, Player.X)
        >>> board.set_cell(0, 6, None) # Clear the cell
        >>> board.is_empty(0, 6)
        True

        # Not yet five in a direction
        >>> board.is_empty(0, 5)
        True
    """
    def count_continuous(from_row: int, from_col: int, d_r: int, d_c: int) -> int:
        """
         Count the number of contiguous stones of the same type
          in a given direction starting from from_row, from_col.

        Args:
             from_row: Start row index.
             from_col: Start col index.
             d_r: Row direction step (+1, 0, -1)
             d_c:Col direction step (+1, 0, -1)

        Return:
             Total count in this direction including the starting stone.
        """
        # Initialize count to 1 to include current placement
        cnt = 1

        # Forward direction
        cur_r, cur_c = from_row + d_r, from_col + d_c
        while(board.in_bounds(cur_r, cur_c) and
              board.get_cell(cur_r, cur_c) == player):
           cnt += 1
           cur_r += d_r
           cur_c += d_c

        # Backwards direction
       # We use the same starting coordinates as we've counted the base cell
       # and now we go backwards in the same line
       # (reusing the same variable naming convention for simplicity)
        cur_r, cur_c = from_row - d_r, from_col - d_c
        while(board.in_bounds(cur_r, cur_c) and
              board.get_cell(  # pylint: disable=too-many-logical-operators
                 cur_r,     cur_c) ==  player):
           cnt +=  1
           cur_r -= d_r
           cur_c -= d_c

        return cnt

     # Define all four principal directional offsets
    directions = [(   0,  1),   # Horizontal to Right
                   (1,   0 ),   #Vertical Down
                   (1,   1),    #Down-right diagonal
                   (-1,  1 )]   #UP-RIGHT DIAGONAL

     for dr, dc in  directions:
        if count_continuous(  row,  col, dr,  dc) >=  5:
           return True

     return False