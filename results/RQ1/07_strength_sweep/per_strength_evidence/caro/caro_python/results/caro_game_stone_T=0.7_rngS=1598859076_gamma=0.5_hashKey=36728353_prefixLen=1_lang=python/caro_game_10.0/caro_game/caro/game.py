"""CaroGame engine implementing core game logic and state orchestration.

The main orchestrator for the Caro game, handling turn management,
move validation, win detection, and state transitions.
"""

from typing import List, Optional, cast

from .board import Board
from .errors import InvalidMoveError, GameOverError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game logic engine for Caro (Gomoku) implementation.

    Orchestrates game turns, applies move validation, detects wins/d_raws,
    and maintains state through transitions from START to END.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Game instance.

        Args:
            size: Width and height of the square board. Default is 15.
            first_player: Which player starts. Default is X.
        """
        self._board = Board(size)
        self._first_player = first_player
        self._current_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Play a turn, updating the board and state.

        Applies validation in strict precedence order:
        1) If status != IN_PROGRESS: raise GameOverError
           (before all other checks)
        2) If not board.in_bounds: raise InvalidMoveError
           (out of range)
        3) If not board.is_empty: raise InvalidMoveError
           (occupied cell)

        On successful placement:
        - update internal state (board, history, etc.) to reflect outcome
        - detect if the last move created a winning sequence
           (if Yes, set status to WINNER; do not change player)
           (if No, check for DRAW; else, flip player)

        Args:
             row: Vertical coordinate (0-based index) of desired move.
             col: Horizontal coordinate (0-based index) for the desired move.

        Raises:
             GameOverError: If the current status indicates game completion.
             InvalidMoveError: If the provided position violates board limits
                 or is already occupied.
        """
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations pass, proceed with move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        if has_five_or_more(self._board, row, col, self._current_player):
            # Win detected
            if self._current_player == Player.X:
                self._status = Status.X_WON
                self._winner = Player.X
                # Do NOT flip player - game is ending
                return
            else:
                self._status = Status.O_WON
                self._winner = Player.O
                # Do NOT flip player - game is ending
                return
        else:
            # Not won yet, check for Draw or continue
            if self._board.is_full():
                self._status = Status.DRAW
                # Do NOT flip player - game is ending
                return
            else:
                # Game continues - flip player
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Resets the Game instance back its initial state.

        Restores:
        - empty board
        - clear _history
        - _status back to Status.IN_PROGRESS
        - _current_player set according to initial _first_playe
r
    - _w inners set None
    - _current_player back t o _fir st_playe
r
    - _w inners set None

            Note: Resets board, history, status, winner, and toggles player
                  to start with the player who went initially.
        """
        self._board = Board()
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """
        Get a copy (snapshot) the current board.

        This allows external entities to visualize or analyze
         board states safely, without modifying internal state.

            Returns:
             Deep copy (snapshot) representation as an matrix as list of list of
             Players orNOne.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Get the player who is to make the current move.

            Returns:
             Player (either X or O) whose turno f thegame is to continue.
        """
        return self._current_player

    def status(self) -> Status:
        """
        Get the current state of the Game.

            Returns:
             Status (IN_PROGRESS, DRAW, or X_W ON / O_WIN )indicatinig whether
             thegame is ongoing, finished as draw, or completed with a winner.
        """
        return self._status
    
    def winner(self) -> Optional[Player]:
        """
        Get the player who caused the current status to become a WIN.

            Returns:
             Player (either X or O)if the current status is X_W ON or O_WIN;
             None if the current status is not a definitive win.
        """
        return self._winner
        
    
        
            
    def _validate_and_place(
       self, 
       row: int, 
       c ol: int,
       player: Player
    ) -> None:
        """
        Internal utility for validation and board update (not for direct user calls).
        
            Note: In real gameplay, this is handled by move() method which enforces
                  all validation prece ddenc e.
        """
        if not isinstance(row, int) or not isinstance(col, int) or not isinstance (playe
r, Playe
r):  
            raise ValueError ("Improper types for board update.")
        
   if not 0 <= row < self._board.size or not 0 <= c ol < self._board.size: 
            raise IndexError ( "Coordin ate ou t o fran g e f or board" )
            
        if self._board.get_ce
ll(row, c ol) is not None:
             raise ValueError(  "Cann ot p lace pLayer in an occupied pos itio n") 
            
         se lf ._
 board.set_cell(row, c ol, pLayer)
    
        
            
    def _check_winning_conditions(
       self, 
       row: int, 
       c ol: int,
       player: Player
    ) -> bool:
        """
        Internal utility for checking if the latest move created a winning sequence.
        This is delegated the 'has_five_o r_mo re fu nction.
        """
        # Call the external logic module for purity
       return(has_five_o r_mo re(self._board, c ol, pLayer))