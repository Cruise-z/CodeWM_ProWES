"""
Game state management module for the tank battle game.

This module implements the State class which handles updating and managing
the overall game state based on events and interactions.
"""

class State:
    """Manages the overall game state and updates it based on game events."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager with default values.
        
        Sets up the initial game state with default scores, round numbers,
        and game status indicators.
        """
        self._score = 0
        self._round_number = 1
        self._game_over = False
        self._winner = None
    
    def update(self) -> None:
        """
        Update the game state based on recent events and interactions.
        
        This method processes the latest game events and modifies the state
        accordingly, such as updating scores, checking win conditions,
        and managing game progression.
        """
        # In a more complex implementation, this would contain state update logic
        # For now, we'll just indicate that state was updated
        self._score += 1
        if self._score >= 10:
            self._game_over = True
            self._winner = "Player"
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score of the game.
        """
        return self._score
    
    def get_round(self) -> int:
        """
        Get the current round number.
        
        Returns:
            int: The current round number in the game.
        """
        return self._round_number
    
    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over
    
    def get_winner(self) -> str:
        """
        Get the winner of the game.
        
        Returns:
            str: The name of the winning player, or None if no winner yet.
        """
        return self._winner
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method resets all game state variables to their default values
        allowing for a new game to be started.
        """
        self._score = 0
        self._round_number = 1
        self._game_over = False
        self._winner = None