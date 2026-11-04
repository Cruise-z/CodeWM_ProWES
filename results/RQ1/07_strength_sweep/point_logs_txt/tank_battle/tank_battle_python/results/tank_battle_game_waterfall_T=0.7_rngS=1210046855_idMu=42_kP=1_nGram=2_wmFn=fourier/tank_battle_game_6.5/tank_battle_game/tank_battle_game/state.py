"""
Game state management module for the tank battle game.

This module implements the State class which handles game state updates
including score tracking and game over conditions.
"""

class State:
    """
    Manages the overall game state including score and game status.
    
    This class encapsulates the game's current state and provides methods
    to update and manage various game aspects like scoring and win/loss conditions.
    """
    
    def __init__(self, initial_score: int = 0, max_score: int = 1000) -> None:
        """
        Initialize the game state with default values.
        
        Args:
            initial_score: Starting score for the game
            max_score: Maximum score threshold to win the game
        """
        self._score: int = initial_score
        self._max_score: int = max_score
        self._game_over: bool = False
        self._game_won: bool = False
    
    def initialize(self) -> None:
        """
        Initialize or reset the game state.
        
        Sets up the game state to its initial conditions, clearing any previous data.
        """
        self._score = 0
        self._game_over = False
        self._game_won = False
    
    def update_score(self, points: int) -> None:
        """
        Update the player's score by adding points.
        
        Args:
            points: Points to add to the current score
        """
        self._score += points
        
        # Check if player has won
        if self._score >= self._max_score:
            self._game_won = True
            self._game_over = True
    
    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            True if the game is over (either won or lost), False otherwise
        """
        return self._game_over
    
    def is_game_won(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            True if the player has won, False otherwise
        """
        return self._game_won
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score of the game
        """
        return self._score
    
    def end_game(self) -> None:
        """
        Finalize the game state.
        
        Marks the game as ended and performs any final cleanup operations.
        """
        self._game_over = True