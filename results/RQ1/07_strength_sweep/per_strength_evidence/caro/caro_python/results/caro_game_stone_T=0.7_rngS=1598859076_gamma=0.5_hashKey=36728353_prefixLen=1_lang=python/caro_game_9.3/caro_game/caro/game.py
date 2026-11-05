"""Engine implementation for Caro game logic.

The CaroGame class orchestrates game state, validation, and rule enforcement.
It manages the board, players, turn management, and win detection.
"""

from typing import List, Optional
from .types import Player, Status
from .move import Move
from .board import Board
from .rules import has_five_or_more
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Core game logic engine for Caro.

    This class encapsulates all aspects of the Caro game: turn management,
    move validation, win detection, and state tracking.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: Width and height of the square board. Default is 15.
            first_player: Player to start the game. Default is X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Play a turn, updating the board and state.

        Validation follows strict order:
        1. Check if the game is already over
        2. Check if the position is in bounds
        3. Check if the position is not occupied
        
        If valid, place the player's stone and update game state.

        Args:
            row: Row index (0-based) for the play.
            col: Column index (0-based) for the play.

        Raises:
            GameOverError: If the current status is not IN_PROGRESS.
            InvalidMoveError: If the position is invalid (out of bounds or occupied).
        """
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations pass; proceed with the play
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
            # Do not change player since game is won
        elif self._board.is_full():
            # Game ends in Draw
            self._status = Status.DRAW
            # Winner remains None
        else:
            # Game continues; switch player
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Clear the board and reset all state variables.

        This returns all values to initial state:
        - Clears the board
        - Clears move history
        - Respects first_player setting
        - Reset status to IN_PROGRESS
        - Winner is None
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Provide a deep copy view of the current board.

        Allows external access to current board without modifying internal state.

        Returns:
             Deep copy (list) representation.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve the player who is to make the current move.

        This reflects the player who is expected at the current moment.

        Returns:
             Player (either X or O) whose turn it is.
        """
        return self._current_player

    def status(self) -> Status:
        """Determine the current status of the running game.

        This indicates if the match is in progress, finished with a winner,
        or ended in a drawn state.

        Returns:
             Game status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Identify which player won the match, if available.

        This is only valid once the status is X_WON or O_WON.
        Otherwise, returns None.

        Returns:
             Winning Player (either X or O) or None if the match is not won yet.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve the sequence of all completed moves in this game.

        This returns a copy (shallow) to maintain encapsulation.

        Returns:
             List of moves making up the complete history.
        """
        return self._history.copy()