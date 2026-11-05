"""CaroGame engine implementing move validation, turn management, and win detection."""

from typing import List, Optional, cast

from .board import Board
from .errors import InvalidMoveError, GameOverError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Engine coordinating Caro game logic, state, and transitions."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Args:
            size: Width and height of the square board. Default is 15.
            first_player: Player to make the first move. Default is X.
        """
        self._board: Board = Board(size)
        self._first_player: Player = first_player
        self._current_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Process a game move.

        Validation follows strict precedence:
        1) If status != IN_PROGRESS: raise GameOverError before other checks
        2) If not board.in_bounds(): raise InvalidMoveError
        3) If not board.is_empty(): raise InvalidMoveError

        On successful placement:
        - Record move in history
        - Check for winning sequence
        - Toggle players unless win condition is satisfied
        - Check for drawn game if board is full

        Args:
             row: 0-based index specifying row of intended cell.
             col: 0-based index specifying column of intended cell.

        Raises:
             GameOverError: If the current status is not Status.IN_PROGRESS.
             InvalidMoveError: If the desired move is invalid (out of
                 bound, or cell occupied).
        """
        if self._status != Status.IN_PROGRESS:
            raise cast(GameOverError, GameOverError("Cannot move: game is over"))

        if not self._board.in_bounds(row, col):
            raise cast(InvalidMoveError, InvalidMoveError("Move off_board"))
            
        if not self._board.is_empty(row, col):
            raise cast(InvalidMoveError, InvalidMoveError("Position filled"))
            
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        if has_five_or_more(self._board, row, col, self._current_player):
            # Win detected
            if self._current_player == Player.X:
                self._status = Status.X_WON
                self._winner = Player.X
            else:
                self._status = Status.O_WON
                self._winner = Player.O
                # Do NOT alternate player
        elif self._board.is_full():
            # Full and no wins -> draw
            self._status = Status.DRAW
        else:
            # Game proceeds to next move
            # Next player
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """
        Reset game to initial state.

        Clear the board, history, reset win status, and return
        current player back to initial first_player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """
        Get a deep copy snapshot of the current board.

        Provides external clients access to current board occupancy
        without risk of mutation.

        Returns:
             List of Lists representing the board matrix.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Get the player who is to make the current move.

        Returns:
             Player to make the current move.
        """
        return self._current_player

    def status(self) -> Status:
        """
        Get the current status of the Caro game.

        Provides external clients access to current state of the match.

        Returns:
             Status enum representing the current situation.
        """
        return self._status
    
    def winner(self) -> Optional[Player]:
        """
        Get the winner if the match has ended in win.

        Query will return None if the match is ongoing or ended in Draw.

        Returns:
             Winning Player if match was decisive, None if Draw or Ongoing.
        """
        return self._winner
        
    def history(self) -> List[Move]:
        """
        Get a copy (shallow) the list of all recorded Moves.

        Provides external clients access to full log history,
        enabling features like replay or analysis.

        Does not allow mutation as it's returned as is
         (shallow copy) to maintain integrity.

        Returns:
             Shallow copy (list reference) to internal history.
        """
        return self._history[:]