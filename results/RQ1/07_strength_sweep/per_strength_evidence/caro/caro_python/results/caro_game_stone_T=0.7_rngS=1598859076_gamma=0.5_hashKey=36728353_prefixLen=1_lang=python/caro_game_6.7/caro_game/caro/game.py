"""CaroGame engine implementing gameplay logic and state orchestration.

This module contains the CaroGame class which orchestrates game state
management, turn handling, validation, and win detection.
"""

from typing import List, Optional, cast

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine managing the Caro game state and logic flow.

    This class encapsulates all aspects of the Caro game: tracking
    board state, handling player turns, validating moves, detecting wins
    or draws, and managing the complete game lifecycle.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game with specified parameters.

        Args:
            size: Width and height of the square board. Default is 15.
            first_player: Player to start the game. Default is Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Play a move for the current player at the specified coordinates.

        This method validates the move according to precise rules:
        1) If the game is already over, raises GameOverError
        2) If the position is not within board limits, raises InvalidMoveError
        3) If the position is already occupied, raises InvalidMoveError
        4) On successful validation:
           - Updates the board with the player's stone
           - Appends movement history
           - Checks for winning condition
           - Updates status and winner if a win is detected
           - Otherwise, checks for a draw or continues to next player
           - Does NOT update player if a winner is declared

        Args:
            row: Row coordinate to place the player stone
            col: Column coordinate to place the player stone

        Raises:
            GameOverError: If the current status is not Status.IN_PROGRESS
            InvalidMoveError: If the position is invalid (out of bounds or already occupied)
        """
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        if has_five_or_more(self._board, row, col, self._current_player):
            # Win detected
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not change player since game is won
        elif self._board.is_full():
            # All positions taken, it's a draw
            self._status = Status.DRAW
        else:
            # Game continues, swap current player
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Resets the entire game to its initial state.

        This clears board occupancy, history, and restores initial game settings:
        - Clears the board to empty state
        - Clears move history
        - Sets game status back to Status.IN_PROGRESS
        - Clears the winner
        - Respects first_player as starting player
        """
        self._board = Board()
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Returns a copy of the current board grid.

        This is meant for inspection purposes to query the board content
        without modifying internal state.

        Returns:
            A two-dimensional list representing the board grid
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Returns the player who is due to make the next move.

        Returns:
            The active player (Player.X or Player.O)
        """
        return self._current_player

    def status(self) -> Status:
        """Returns the current status of the game.

        This indicates if the game is ongoing, finished with a winner,
        or ended in a draw.

        Returns:
            One of Status.IN_PROGRESS, Status.X_WON, Status.O_WON, or Status.DRAW
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Returns the player who won the game, if applicable.

        This returns None if the status is not a win condition.

        Returns:
            Winning Player (Player.X or Player.O) or None if the game is not won yet
        """
        return self._winner

    def history(self) -> List[Move]:
        """Returns a copy of the complete move history.

        This allows external components to review the sequence of moves
        without altering the internal history list.

        Returns:
            A list of all recorded Moves in sequential order
        """
        return self._history.copy()