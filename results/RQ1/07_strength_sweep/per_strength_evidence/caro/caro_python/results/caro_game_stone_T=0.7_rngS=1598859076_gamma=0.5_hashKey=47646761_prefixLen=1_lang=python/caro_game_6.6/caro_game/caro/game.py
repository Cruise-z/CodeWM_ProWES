"""
Orchestration engine for the Caro (Gomoku) game.

This module contains the CaroGame class which orchestrates the gameplay,
managing board updates, player turns, win detection, and game state transitions.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.move import Move
    from caro.types import Player, Status

from caro.board import Board
from caro.move import Move
from caro.types import Player, Status
from caro.rules import has_five_or_more
from caro.errors import InvalidMoveError, GameOverError


class CaroGame:
    """
    Orchestration engine for the Caro (Gomoku) game.
    
    This class manages the overall game state, including board management,
    player turns, win detection, and game reset capabilities.
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new CaroGame instance.
        
        Args:
            size: The dimension of the square board (defaults to 15 for standard Gomoku)
            first_player: The player to make the first move (defaults to Player.X)
        """
        self._board: 'Board' = Board(size)
        self._current_player: 'Player' = first_player
        self._first_player: 'Player' = first_player
        self._status: 'Status' = Status.IN_PROGRESS
        self._winner: 'Player | None' = None
        self._history: List['Move'] = []
        
    def move(self, row: int, col: int) -> None:
        """
        Execute a player move at the specified coordinates.
        
        Args:
            row: The row index where the player wants to place a stone
            col: The column index where the player wants to place a stone
            
        Raises:
            GameOverError: If the game has already ended (won or drawn)
            InvalidMoveError: If the move is invalid (out of bounds or occupied cell)
        """
        # Step 1: Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move in a completed game")
        
        # Step 2: Validate boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Position is out of board bounds")
        
        # Step 3: Validate emptiness
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Position is already occupied")
        
        # Step 4: Make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)
        
        # Step 5: Check for a winner
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set the winner and game status
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do NOT change current player since the game is now over
            return
        
        # Step 6: Check for a draw
        if self._board.is_full():
            self._status = Status.DRAW
            return
        
        # Step 7: Toggle to the next player
        self._current_player = Player.O if self._current_player == Player.X else Player.X
        
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        
        This method clears the board, resets the history, and restores
        the starting game conditions including the first player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []
        
    def board(self) -> List[List['Player | None']]:
        """
        Get a snapshot of the current game board.
        
        Returns:
            A deep copy of the board's grid showing current game state
        """
        return self._board.to_matrix()
        
    def current_player(self) -> 'Player':
        """
        Get the player whose turn it currently is.
        
        Returns:
            The Player object for the current active player
        """
        return self._current_player
        
    def status(self) -> 'Status':
        """
        Get the current game status.
        
        Returns:
            The Status enumeration indicating current game state
        """
        return self._status
        
    def winner(self) -> 'Player | None':
        """
        Get the player who won the game, if any.
        
        Returns:
            Player object if there is a winner, None otherwise
        """
        return self._winner
        
    def history(self) -> List['Move']:
        """
        Get the history of moves made in the current game.
        
        Returns:
            A shallow copy of the history list containing all Moves
        """
        return self._history[:]  # Return a shallow copy