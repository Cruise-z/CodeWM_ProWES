"""
Orchestration engine for the Caro game.

This module contains the CaroGame class which coordinates the game mechanics,
including move validation, turn management, win detection, and game state changes.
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
    Orchestration engine for a Caro game.
    
    This class manages the overall game state, including the board, player turns,
    game status, and move history. It enforces game rules and validates moves
    according to strict precedence.
    
    Attributes:
        _board (Board): The game board representing the current game state.
        _current_player (Player): The player whose turn it currently is.
        _first_player (Player): The player who starts the game.
        _status (Status): Current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        _winner (Player | None): Winner if game has ended in a win, otherwise None.
        _history (list[Move]): List of all moves made in the current game.
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new CaroGame instance.
        
        Args:
            size (int): The size of the square board (default 15). Must be >= 1.
            first_player (Player): The player to go first (default Player.X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []
    
    def move(self, row: int, col: int) -> None:
        """
        Execute a move for the current player at the specified position.
        
        This method implements the core game mechanics with strict validation
        precedence:
          1) If game is not IN_PROGRESS, raise GameOverError
          2) If coordinates are out of bounds, raise InvalidMoveError
          3) If cell is occupied, raise InvalidMoveError
          4) If valid, place the player's stone and update state accordingly:
             - Check for a winning condition
             - If won, set appropriate status and winner, then halt turn
             - If board is full, set DRAW status
             - Otherwise, switch player for next turn
        
        Args:
            row (int): Row index for the new stone (zero-based).
            col (int): Column index for the new stone (zero-based).

        Raises:
            GameOverError: If called when the game is not in progress.
            InvalidMoveError: If coordinates are outside the board or
                              cell is occupied.
        """
        # Step 1: Game over validation
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move when the game is not in progress")
        
        # Step 2: Boundary check
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Position is out of board bounds")
        
        # Step 3: Occupancy check
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Position is already occupied")
        
        # Step 4: Execute move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)
        
        # Check for a winning move
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine winner and set corresponding status
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not switch player since the game is now over
            return
        
        # If no win, check for a draw
        if self._board.is_full():
            self._status = Status.DRAW
            return
        
        # If neither win nor draw, proceed to next player
        self._current_player = Player.O if self._current_player == Player.X else Player.X
    
    def reset(self) -> None:
        """
        Reset the game to initial state.
        
        This method clears the board, resets the history, winner, and status
        to their initial configuration, and restores the starting player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []
    
    def board(self) -> List[List['Player | None']]:
        """
        Obtain the current game board as a 2D list.
        
        This method provides a snapshot of the board that can safely
        be inspected by external components without affecting internal state.
        
        Returns:
            list[list[Player | None]]: A deep copy of the board's current state.
        """
        return self._board.to_matrix()
    
    def current_player(self) -> Player:
        """
        Obtain the player whose turn it currently is.
        
        Returns:
            Player: The player whose turn it is.
        """
        return self._current_player
    
    def status(self) -> Status:
        """
        Obtain the current game status.
        
        Returns:
            Status: The game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status
    
    def winner(self) -> Player | None:
        """
        Obtain the player who won if the game has finished in a win.
        
        If the status is not X_WON or O_WON, this returns None.
        If the status is DRAW, this also returns None.
        If the status is still IN_PROGRESS, this returns None.
        
        Returns:
            Player | None: The winning player or None if not applicable.
        """
        return self._winner
    
    def history(self) -> List[Move]:
        """
        Obtain the history of moves made in the current game.
        
        This provides a list containing records of all successful moves.
        Changes to this returned list do not affect the internal game history.
        Tests should not attempt to modify this list.
        
        Returns:
            list[Move]: A shallow copy of the history list.
        """
        return self._history[:]  # Shallow copy