"""Orchestration engine for the Caro game.

This module implements the core CaroGame class responsible for managing
the game state, enforcing move rules, and coordinating win/draw detections.
"""

from typing import List
from .board import Board
from .errors import InvalidMoveError, GameOverError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine managing Caro game state and logic."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new Caro game.

        Args:
            size: The dimension of the square board (size x size). Must be >= 1.
            first_player: The player who starts the game. Default is Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a move for the current player at the specified coordinates.

        The method enforces validation precedence:
        1. First checks if the game status permits moves; raises GameOverError if not.
        2. Then verifies coordinates fall within board bounds.
        3. Finally confirms target cell is vacant.

        On successful execution:
        - Updates board with player's stone
        - Records move history
        - Checks win condition (5 or more connecting stones)
        - Updates status accordingly:
            - If win: sets appropriate WIN status, sets _winner, does not toggle player
            - If no win but board full: sets DRAW status
            - Otherwise: toggles player and keeps IN_PROGRESS status

        Args:
            row: The row coordinate where the stone is to be placed
            col: The column coordinate where the stone is to be placed

        Raises:
            GameOverError: If the current game status prevents moves,
                           i.e., the game isn't in progress
            InvalidMoveError: If the coordinates lie out-of-boundary or the
                              target cell isn't empty
        """
        # Check if move is allowed
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate coordinates
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate empty cell
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Apply move
        self._board.set_cell(row, col, self._current_player)
        
        # Record move
        self._history.append(Move(row, col, self._current_player))

        # Check for win condition after placing the stone
        win_check_result = has_five_or_more(
            self._board, 
            row, 
            col,
            self._current_player
        )

        if win_check_result:
            if self._current_player is Player.X:
                self._status = Status.X_WON
            else:  
                self._status = Status.O_WON
            
            self._winner = self._current_player
        elif self._board.is_full():
            self._status = Status.DRAW
        else:  
            if self._current_player is Player.X:
                self._current_player = Player.O  
            else:  
                self._current_player = Player.X

    def reset(self) -> None:
        """
        Reset the game to initial state.

        Resets the underlying board to empty state.
        Resets game status, cleared history, and resets the current player
        to the first player defined at game creation.
        """
        self._board = Board(self._board.size())  
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None 
        self._history.clear()

    def board(self) -> List[List[Player]]:
        """
        Return a deep copy of the current board layout.

        Provides read access to the current board representation.
        External observers can safely view this state
        without affecting actual board internals.

        Return:
            Deep copy of the internal board (list[list of players or Nones])
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Return currently active player.

        Return:
            The current player (Player.X or Player.O)
        """
        return self._current_player
    
    def status(self) -> Status:  
        """
        Return current game status.

        Return:
            Current game status (e.g. IN_PROGRESS, X_WON)
        """
        return self._status

    def winner(self) -> Player:
        """
        Return winner if a win condition has occurred.
         
        Return:
            The victorious player (Player.X or Player.O)
            None if neither won (e.g. DRAW or IN_PROGRESS)
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Return a shallow copy of the history.

        Provides read access to the recorded moves of the current
        gameplay sequence. Modifications to returned list will not affect game.

         Return:
            Copy of the internal list of moves made so far (shallow)
         """
        return self._history[:]