"""
Game state update module for the tank battle game.

This module implements the logic for updating the game state based on
collision events and other game conditions.
"""

from typing import Optional, Tuple


class State:
    """
    Game state management class for the tank battle game.
    
    This class handles the updating of game state based on collision events
    and other game conditions, tracking whether the game has ended.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state.
        
        Sets up the initial game state including score tracking and game over status.
        """
        self._score: int = 0
        self._game_over: bool = False
        self._lives: int = 3
    
    def update(self, collision_result: Optional[Tuple[str, Tuple[float, float]]]) -> None:
        """
        Update the game state based on collision events.
        
        This method processes collision information and updates the game state accordingly,
        such as increasing score or decreasing lives.
        
        Args:
            collision_result (Optional[Tuple[str, Tuple[float, float]]]): 
                The result of collision detection, containing collision type and position,
                or None if no collision occurred.
        """
        # If no collision, do nothing
        if collision_result is None:
            return
        
        # Extract collision information
        collision_type, _ = collision_result
        
        # Handle different types of collisions
        if collision_type == "tank_projectile_collision":
            # Increase score when collision occurs
            self._score += 10
            
            # Decrease lives when collision occurs
            self._lives -= 1
            
            # Check if game should end
            if self._lives <= 0:
                self._game_over = True
    
    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score of the game.
        """
        return self._score
    
    def get_lives(self) -> int:
        """
        Get the number of lives remaining.
        
        Returns:
            int: The number of lives left for the player.
        """
        return self._lives
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method resets the score, lives, and game over status to their initial states.
        """
        self._score = 0
        self._game_over = False
        self._lives = 3