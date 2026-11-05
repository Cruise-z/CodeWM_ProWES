"""Orchestration module for the Caro game logic."""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Main engine for managing Caro game state and transitions."""
    
    def __init__(
        self, 
        size: int = 15, 
        first_player: Player = Player.X
    ) -> None:
        """Initialize a new Caro game.

        Args:
            size: The width and height of the square board. Defaults to 15.
            first_player: Which player starts the game. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.

        Args:
            row: The row coordinate where the move is placed.
            col: The column coordinate where the move is placed.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the position is out of bounds or occupied.
        """
        # Validate that the game is still in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate that the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Make the move if all validations pass
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for a win after placing the marker
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine the winning player
            winner = self._current_player
            # Set game status and winner
            self._status = Status.X_WON if winner == Player.X else Status.O_WON
            self._winner = winner
        elif self._board.is_full():
            # The game ends in a draw because the board is full and no player has won
            self._status = Status.DRAW
        else:
            # Switch to the next player
            # The current player alternates between X and O
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears all moves, resets the board to empty, and restores the initial game configuration.
        """
        # Reset the board
        # We recreate a fresh Board instance rather than clearing the grid in place
        # to ensure consistent and predictable state management 
        self._board = Board(self._board.size)

        # Clear game history
        self._history.clear()

        # Reset game status
        self._status = Status.IN_PROGRESS
        # Reset the winner
        self._winner = None

        # Reset the first player and starting player
        # The current player should be set back to the first player
        # for a fresh start of the same game 
        self._current_player = self._first_player

    def board(self) -> List[List[Optional[Player]]]:
        """Return the current state of the board.

        Returns:
            A matrix copy of the internal game board representation.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Return the player whose turn it currently is.

        Returns:
            The current active player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Return the current status of the game.

        Returns:
            The current state of the game (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Return the winning player if there was one.

        Returns:
            The player who won the game if there was one; 
            otherwise, returns None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Return the history of all moves made in the game.

        Returns:
            A shallow list copy of the Move records made in the order of the game. 
        """ 
        return self._history.copy()