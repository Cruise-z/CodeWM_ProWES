"""Orchestration engine for the Caro game.

Thismodule implements the core CaroGame class, which manages
the game state, validation precedence, and win/draw detection.
"""

from typing import List, Optional
from .board import Board
from .errors import InvalidMoveError, GameOverError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for the Caro (Five Stones) game.

    This class orchestrates game mechanics like turn management,
    move validations, state transitions, and win/draw detections.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initializes a new game instance.

        Args:
            size: The dimension of the square board (must be >= 1). Defaults to 15.
            first_player: The player starting first. Defaults to Player.X.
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
            1. First checks if the game is already over (GameOverError),
            2. Then verifies board boundaries (InvalidMoveError),
            3. Then verifies cell emptiness (InvalidMoveError),
            4. Finally makes a valid placement and checks for win/draw.

        When placed:
            - Updates internal board representation,
            - Records move in the history,
            - Checks win condition (if won, sets appropriate status/winner,
              player is NOT toggled), and
            - If not winning and board not full, toggles player.

        Raise:
            GameOverError: If the current_game status is not Status.IN_PROGRESS.
            InvalidMoveError: If the coordinates fall outside the grid or
                              cell is already occupied.
        """
        # 1. Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Check board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Check cell occupation
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # 4. All validations passed: update the state
        self._board.set_cell(row, col, self._current_player)
        
        # Register move in the history
        self._history.append(Move(row, col, self._current_player))

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Toggle player for the next turn
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to initial empty state.

        Resets board to empty, erases all history, sets _status
        back IN_PROGRESS, _winner to None, and current player
        resets to the first starting player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Returns an immutable copy of the internal board representation.

        Useful for observation and UI updates without modifying the state.

        Return:
            Deep copy of the internal board (list[list[Player | None]])
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Returns which Player is currently active.

         Return:
             The current player (Player X or O).
        """
        return self._current_player

    def status(self) -> Status:
        """Returns current GameState Status.

         Return:
             Current match status (e.g. IN_PROGRESS, DRAW, etc.)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Returns winning player if any.

         Return:
             The Winner (Player X or O) if a win condition is met;
              Otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Returns an immutable copy of the history.

         Return:
             A shallow copy of the history list (List[Move]).
        """
        # Returning a shallow copy prevents external mutations
        return self._history[:]