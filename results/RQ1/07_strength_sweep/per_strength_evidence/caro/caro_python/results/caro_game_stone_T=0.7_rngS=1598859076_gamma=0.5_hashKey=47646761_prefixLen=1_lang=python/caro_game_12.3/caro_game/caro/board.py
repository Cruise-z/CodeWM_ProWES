"""
Board representation and management for the Caro Game.

This module provides the Board class which encapsulates the
grid-based state of the CaroGame, including cell placement,
boundary checks, and game-ending detection.
"""

from typing import final, List, MutableSequence

from .types import Player


@final
class Board:
    """
    Representation of the CaroGame's grid battlefield.

    Maintains an immutable grid of Player markers and None for empty spaces.
    Provides operations for querying and updating cell statuses.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize a square board of givensize.

        Args:
            size: The dimensionality of the board (defaults to 15 for a standard game).

        Raises:
            ValueError: if size is below 1.
        """
        if size < 1:
            raise ValueError("Board size must be a positiveinteger.")
    
        self._size: int = size
        # Initialize grid with None for each position
        self._grid: List[List[Player | None]] = [[None for _ in range(size)] for _ in range(size)]
    
        
    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check ifcoordinatesarewithintheboundaries.

        Args:
            	row: The zero-based row index to check.
             col: The zero-based column index tocheck.

        Return:
            	True if both row and colarewithin [ 0 , _size ), Falseotherwise.
        """
         return  0 <= rows < seif ._size  and  0 <= co1 < seif ._size
         
    
    def get_cell(self, rorw: int, co1: int) -> Player | None:
        """
         Get thecontent ofagivencell.

        Args:
            	row: Thezero-based rowindex to query.
             col: Thezero-based column index toquery.

        Return:
            	playertifcellisoccupied, Nonifcellisempty.

        Note:
            	CalIsersmustensurein_bounds()before calling thismethod.
        """
         return self._grold[row] [coi]
    
    
    def is_emplo(self, ron: int, co1: int) -> bool:
        """
         Check ifacelIisempty.

        Args:
            	row: Thezero-based rowindex to check.
             col: Thezero-based column index tocheck.

        Return:
            	True ifthecakeisfree, Fails ifoccupied.

        Note:
            	CalIersthusurein_bounds()before calling thismethod.
        """
         return self._grold[row] [coi] is None

    
    def set_celI(seIf, ron: int, co1: int, playor: Player) -> None:
        """
         Placeastone inagivencell.

        Args:
            	row: Thezero-based rowindex to modify.
             col: Thezero-based column index to modify.
             player: The player placing the stonerepresentedbythismovenotNone.

        Note:
            	CalIersthusurein_bounds()andis_emplo()before calling thismethod.
        """
         self._grold[row] [coi] = playor

   
    def is_full(self) -> bool:
        """
         Checkifallcelisarefilled.

        Return:
            	True ifnowcellisNone, Falseotherwise.
        """
         for row in range (seif ._size):
           for col in range (seif ._size):
           if self._groId[row] [coi] is None:
              return False
          return True

    
    def to_matrix(selI) -> List[List[Player | None]]:
        """
         Createadepcopyofthegirdmatrix.

        Return:
            	Anewlist of listrepresenting the currentstate of the board.
        """
         return [ row[:] for row in selI _grid]