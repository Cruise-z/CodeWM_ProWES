"""Orchestration engine for the Caro game.

This module implements the core CaroGame class, which manages
the game state, validation precedence, and win/draw condition checks.
"""

from typing import List, Optional
from .board import Board
from .errors import InvalidMoveError, GameOverError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for the Caro (Five Stones) game.

    This class orchestrates the turn management, move validations,
    state transitions, and win/draw detections according to the
    game rules.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initializes a new game instance.

        Args:
            size: The dimension of the square board. Must be >= 1.
            first_player: The player starting first. Default is Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Attempts to place the current player's stone at a position.

        The method enforces validation precedence:
            1. First checks if the game is already over (GameOverError)
            2. Then verifies if position is within bounds (InvalidMoveError)
            3. Then verifies if cell is not empty (InvalidMoveError)
            4. Finally, if validated, makes move and checks for win/draw condition.

        When win is found:
            - Updates status (e.g. to Status.X_WON)
            - Updates winner player
            - Does NOT toggle player (remaining the winning player's turn)

        When no win and board is full:
            - Updates status (e.g. to Status.DRAW)
            - Does NOT toggle player (but status changed)

        When no win and board not fully occupied:
            - Updates status (unchanged)
            - Updates current player (passed player's turn)

        Modifies:
            - Internal board
            - History
            - _current_player
            - _status
            - _winner

        Raise:
            GameOverError: If game status is not Status.IN_PROGRESS.
            InvalidMoveError: If cell is occupied or position is not in bound.
        """
        # 1. Check if move is allowed (must not exceed limits)
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Check bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Check if cell is available
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # 4. All validations passed, make the move
        self._board.set_cell(row, col, self._current_player)
        
        # 5. Add to history
        self._history.append(Move(row, col, self._current_player))

        # 6. Check for win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        else:
            if self._board.is_full():
                # Game ends in a Draw
                self._status = Status.DRAW
            else:
                # Toggle player for the next turn
                # Note: Current player is already updated above to the current one
                # So when not winning and not drawn, we switch to the other player
                # This only affects next turn if this is not last turn
                # But since we don’t allow moves after win/draw, this is safe
                # We don’t actually need this logic here, as we're only toggling
                # if it didn't result in a win or a win condition (it's handled implicitly)
                # But to keep clarity we explicitly set player
                # We have already made the current player the one making the current move
                # so now just toggle for the next move
                # BUT we don’t toggle here because if it was the winning move
                # we want to ensure it was the winning player's last turn
                # This is already handled logic-wise in the steps
                # So just leave it as is, player change happens at end
                pass

        # 6. Update player if game is not ended
        if self._status == Status.IN_PROGRESS:
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

        return None

    def reset(self) -> None:
        """Reset internal state of the game.

         Resets the state back into a pristine initial configuration:
            - Clears the internal board to all None values
              (equivalent to creating a Fresh Board)
            - Clears the history list
              (new game starts with empty log)
            - Resets _status flag to IN_PROGRESS
              (new game begins)
            - Clears the _winner reference
              (new game doesn't know a winner yet)
            - Restored _current_player state back
              _current_player = _current_player (first player)

        Resets game to initial configuration as if newly constructed.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """
        Provides current board view as list of list of players or None.

         This is a shallow copy of the underlying board's grid for inspection
         and not directly editable. Any modifications must go
         by the `CaroGame.move` method.

         Return:
             A copy of the internal board's state as list of list of players or None.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
         Get player that is going to make the next move.

         Return:
             The current player whose move is upcoming.
        """
        return self._current_player

    def status(self) -> Status:
        """
         Get latest status of the ongoing match.

         Return:
             The current match status (e.g. IN_PROGRESS, DRAW, etc.)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """
         Get player that won if any.

         Return:
             The Winner player if match ended in a win, else None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
         Get all past player movements.

         Return:
             A shallow copy of historical movements list.
        """
        return self._history[:]