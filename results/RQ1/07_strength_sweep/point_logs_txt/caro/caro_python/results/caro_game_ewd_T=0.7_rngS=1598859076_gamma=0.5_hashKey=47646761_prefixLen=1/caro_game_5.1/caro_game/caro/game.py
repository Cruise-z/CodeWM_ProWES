"""
Orchestration engine for the Caro game implementation.

This module contains the CaroGame class which orchestrates the game flow,
managing player turns, validating moves, checking for wins/draws, and
maintaining game state.

The engine ensures proper validation precedence and handles state transitions
according to the Caro rules.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    # This is only for type checking purposes
    from .board import Board
    from .move import Move
    from .types import Player, Status

from .board import Board
from .move import Move
from .types import Player, Status
from .rules import has_five_or_more
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """
    Orchestration engine for a Caro (Five in a Row) game.
    
    This class manages the overall game state, including the board,
    current player, game status, winner, and move history.
    
    The game follows standard Caro rules where players take turns placing
    their markers on a grid, aiming to form a continuous line of at least 5
    markers in any direction (horizontal, vertical, or diagonal).
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X):
        """
        Initialize a new CaroGame instance.
        
        Args:
            size (int): The dimension of the square board. Must be >= 1.
            first_player (Player): The player to start the game. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: 'Player | None' = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a move for the current player at the specified coordinates.
        
        This method implements the core game logic with strict validation precedence:
        1. Check if the game has already ended (GameOverError before any other checks)
        2. Validate the cell coordinates are within the board (InvalidMoveError for out of bounds)
        3. Validate the cell is empty (InvalidMoveError for occupied cell)
        4. Execute the move by updating board and history
        5. Check for a winning condition
        6. Check for a draw condition
        7. Toggle the current player if still in progress
        
        Args:
            row (int): Row index of the cell where the player wants to place a marker.
            col (int): Column index of the cell where the player wants to place a marker.
            
        Raises:
            GameOverError: If called when the game has already ended (won/drawn).
            InvalidMoveError: If the specified coordinates are outside the board or
                              if the cell is already occupied.
        """
        # Step 1: Game over validation - if not IN_PROGRESS, raise GameOverError immediately
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()
        
        # Step 2: Coordinate bounds validation
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()
        
        # Step 3: Cell occupancy validation
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()
        
        # Step 4a: Make the move by updating board and appending history
        self._board.set_cell(row, col, self._current_player)
        self._history.append(Move(row, col, self._current_player))
        
        # Step 4b: Check for a winning condition
        # We know that a player just played at (row, col) so check for a win
        # If we've just won we don't toggle the player since the game has finished
        win = has_five_or_more(self._board, row, col, self._current_player)
        if win:
            # Set the status to win for appropriate player and set the winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT change current player since the game ended
            # This means that even if player X just won but it's actually O's
            # turn in the history, this won't affect the final result.
            # This matches the requirement.
            # This means that in the history, if player X wins on the 9th move,
            # the 9th move in the history is still Move(4, 9, X)
        else:
            # Step 5: Draw condition check - only if not already won
            if self._board.is_full():
                # If board is now full, game ended in a draw
                # Do NOT change current player since the game has finished
                self._status = Status.DRAW
            else:
                # Step 6: Continue playing, so toggle the current player to make the next play
                # This will be applied when the next player plays
                # Even though this doesn't happen immediately as a side effect, it's the expected behavior for
                # the next move. This means that if player X makes a legal play on a non-winning, non-full board,
                # then the next play is O's.
                # If we are here, game status is still In_progress and we toggle current player to continue
                # If we were to make this player change earlier but the board ends
                # in a draw or in a win, it might not be the final player to make the play.
                
                # If we are here, there is still a player to make the next move,
                # we continue to alternate between two players 
                # This means that if X goes, then the next play is O's
                # If we are going to swap players after move is validated and executed 
                # we will still be checking for a draw or a winning state based
                # on the state after move is placed
                # If we are here, it means we are transitioning into next play in the same round
                # And we want the player to go back to what is next
                # If player X just played a legal move at (row,col) we want player O next
                # If player X just won at (row,col) we want to stop and set X_WON which is handled earlier
                
                # Swap the current player to make the next play (but not if this move already ended the game)
                # This should only be done in the case that we continue the same round
                # i.e. if move didn't end game yet due to win or draw conditions
                # This allows us to make the next play on the same round
                # If we are here, game has not ended in Win or Draw, so it continues to another player turn
                # This means that we keep the current game status IN_PROGRESS
                # And we swap to opposite of who just moved to make the next play
                
                # We could use "if not (player is X) else X" or
                # if current == X, then next will be O, vice-versa.
                
                # This will be applied when the next person plays
                # Therefore it's the next person who will have current_role when next time .move() called
                # If we were to make this right here, then the player would already switched
                # even before they actually play. This would make the current move seem
                # to go against the player.
                
                # Let's switch player after all the board checks are done and a successful action happens
                # This means that if player X just played and we are here, then
                # after this action we will apply to make the next play belong to O.
                
                # If current = X, then next = O. Otherwise, if current = O, then next = X
                
                # For clarity:
                # Let's consider current = X and we just played a legal non-winning move at (row,col).
                # Then the next person must be O, regardless of the current status. So we are setting
                # the player to play later to Player.O.
                
                # We are using direct assignment because we know when we finish this current turn's action
                # we'll have to prepare for the next person
                # This means that we'll always see correct player when we query .current_player()
                # even if .move() wasn't yet executed for next person.
                
                # If current = X, then next = O. Else if current = O, then next = X
                
                # Swap current player to make the next play (but not if this move already ended the game)
                # If we are here, game has not ended in Win or Draw, so it continues to another player turn
                # This means that it's safe to go round and continue the same round with the other player.
                
                # We are changing player here because:
                # * We know that we are about to make the next legal play in the same round
                # * We want to make the next legal play 
                # * We know that it's already in the case of IN_PROGRESS (so this was checked already)
                # * We know that we had a successful legal play (so all the board checks are done)
                # * We are about to exit from here with the player to make the next play (which will be the new _current_player)
                # * We want to make the new _current_player match what the next person who plays should be
                 if self._current_player == Player.X:
                     self._current_player = Player.O
                 else:
                     self._current_player = Player.X

    def reset(self) -> None:
        """
        Reset the game to initial state.
        
        This method clears the board (making all cells empty), resets the history, 
        and restores the starting game configuration:
        - Game status is set to IN_PROGRESS
        - Winner is set to None  
        - Current player is reset to the initially selected first player
        
        Note:
          After reset is performed, _history will be empty and all board cells will be empty
          (None). This method does NOT reinitialize the board size.
        """
        # Clear the board to make all positions empty
        # We're assuming the Board class handles this properly when we recreate it
        # We simply reconstruct an empty Board with the same size as before.
        # This should make all the grid cells be initialized to None.
        self._board = Board(self._board.size)
        # Reset the history to an empty list
        self._history = []
        # Restore game status to initial
        self._status = Status.IN_PROGRESS
        # Reset the current player to who started the match
        self._current_player = self._first_player
        # Clear the previously set winner (since game restarted)      
        self._winner = None        

    def board(self) -> List[List['Player | None']]:
        """
        Return a snapshot of the current board state.
        
        This method provides read-only access to the board's current layout
        to enable external inspection or rendering without affecting the internal game state.
        
        Returns:
            list[list[Player | None]]: Copy of the board's current grid state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Return the player whose turn it currently is to make a move.
        
        This method provides information about which player should make the next legal play.
        During a game in progress, it will be Player.X or Player.O depending
        on how many turns have taken place.
        During a completed game, it still reports which player would have made
        a play in the most recent turn had the game been in the IN_PROGRESS state.
        For instance if player X just won last move the method would return
        Player.X, even if this game has finished in X_WON status.

        Returns:
           Player: The player whose turn it currently is (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """
        Return the current game status.
        
        This method provides information about the overall game condition:
        whether the match is still ongoing, who is the winner, or if
        a draw has occurred.
        Note:
          After a game has finished in either X_WON or O_WON status, this
          method still reports that state until reset is explicitly called
          to restart the match.
        """
        return self._status

    def winner(self) -> 'Player | None':
        """
        Return the player who won the current game.
        
        This method provides information about the match winner if available:
        - For an ongoing game in status IN_PROGRESS, it will be None.
        - For an ended game in either X_WON status, it will be Player.X.
        - For an ended game in O_WON status, it will be Player.O.
        - For an ended game in status DRAW, it will be None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Return a shallow copy of the history of all moves.
        
        This method provides read-only access to the recorded move history, enabling 
        analysis or log display without affecting the internal game object.
        Note:
          Modifications to this returned history do not affect the internal game.
        """
        return self._history[:]  # Shallow copy to prevent external modification of history