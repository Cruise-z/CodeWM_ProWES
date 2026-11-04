"""
Game state update module for the tank battle game.

This module implements the logic for updating the game state
based on the current game conditions and events.
"""

class State:
    """
    Game state management system for the tank battle game.
    
    This class handles the updating and maintenance of game state
    information such as scores, round status, and game progression.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial game state including score, round number,
        and game status indicators.
        """
        self._score = 0
        self._round_number = 1
        self._game_over = False
        self._winner = None
    
    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method performs state transitions and updates based on
        game events such as collisions, scoring, and game progression.
        """
        # In a more complex implementation, this would:
        # 1. Update scores based on hits or misses
        # 2. Check win/lose conditions
        # 3. Update round information
        # 4. Manage game progression states
        
        # Placeholder implementation - increment round number
        self._round_number += 1
        
        # Simple state update: check if game should end
        # This is a placeholder for more complex game over conditions
        if self._round_number > 10:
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
            int: The current round number.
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
            str: The name of the winning player/team, or None if no winner.
        """
        return self._winner
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        Clears all game progress and resets to the starting state.
        """
        self._score = 0
        self._round_number = 1
        self._game_over = False
        self._winner = None