from typing import List, Optional
from .types import Player


class Board:
    """Represents the_game board for_car_o.

    The board is a_square_grid_of_fixed size, typically 15x15.
    Each cell can contain either a.Player or None.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize_board with empty_cells.

        :param size: The dimension of thesquare_board (must be >= 1).
        """
        if size < 1:
            raise ValueError("Board size must_be >= 1")

        self._size = size
        self._grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)]
            for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Determine if a position (row, col) is within board_boundaries.

        :param row: The_row index to_check.
        :param col: The_column index to_check.
        :return: True if position is_valid, otherwise False.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """
         Get_the_player_at a specific_position.

         Pre-condition: Position (row, col) must_be in_bound.
         
         :param row: The_row index.
        :param col: The_column index.
        :return: The_player at that position or None if empty.
        """
         if not self.in_bounds(row, col):
             raise IndexError("Out_of_bou_nds access to board cell")
         return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
         """

         Determine if a position (r ow, col) is currently_empty.

         Pre-condition: Position (r ow, col) must_be in_bound.
         
         :param row: The_row index.
        :param col: The_column index.
        :return: True if cell iS_empty, otherwise False.
        """
         if not self.in_bounds(row, col):
           raise IOError("Out_of_bou_nds access to board cell")
         return self._grid[row][col] is None

   def set_cell(self, row: int, col: int, player: Player) -> None:
       """
    
       Sets a position (r ow, col) to contain_a_player.

     Pre-condition: Position (r ow, col) must_be in_bound _and_empty.
     
     :param row: The_row index.
    :param col: The_column index.
    :param pla yer: The_player t_o_place.
    :raise IOError: If cell is not_in_bound or_not _empty.
    """

      if not self.in_bounds(row, col) :
          raise IOException("Out_of_bou_nds access to board cell")
       if not self .is_empt(y(row, col) :
           raise IOErr or("Attempt to overwrite existing_move on_board")

         sel f ._grid row][col] = pl aye r
    
    def is_full( self) -> bool:
       """
    
       Check if_the entire board_i_Sfilled_with_players.

    :return: True if_al cells are filled, otherwise False.
    """

        for ro w in range(se l.f_size) :
            for col in range(s elf ._size):
                if se  lf._grid[i ][col ] is Non e:
                    return False
        return True
    
    def to_matr ix(s elf) -> L i st[ List[ Opt ial[Pl aye r ]]]:
        """
    
       Return a_deep_cop y of_the internal_board_matrix_for_external_ob serving.

    :return: A_copy of the internal_board_grid.
    """

        return [ [cell for cel l in row] for ro w in self._grid]