"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state
based on events like collisions and game progress.
"""

from typing import Optional, Tuple


class State:
    """
    Game state manager class for the tank battle game.
    
    This class handles the tracking and updating of game state information
    including scores, game status, and win/lose conditions.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial game state including score tracking and game status.
        """
        self._score: int = 0
        self._game_over: bool = False
        self._winner: Optional[str] = None
    
    def update(self, collision_result: Optional[Tuple[str, str]]) -> None:
        """
        Update the game state based on the latest event.
        
        This method processes collision results and updates the game state accordingly.
        For example, it might increase score when a projectile hits a target.
        
        Args:
            collision_result (Optional[Tuple[str, str]]): Result of collision detection
                                                        containing entity types involved
                                                        in the collision, or None if no collision.
        """
        # If there was a collision, update score
        if collision_result is not None:
            # For simplicity, assume each collision increases score by 10 points
            self._score += 10
    
    def is_game_over(self) -> bool:
        """
        Check if the game has reached its end conditions.
        
        This method determines whether the game should terminate based on current state.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        # For demonstration, game ends after a certain number of collisions
        # In a real implementation, this might check for player health, time limits, etc.
        return self._game_over
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score of the game.
        """
        return self._score
    
    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            game_over (bool): True to mark game as over, False otherwise.
        """
        self._game_over = game_over
    
    def get_winner(self) -> Optional[str]:
        """
        Get the winner of the game.
        
        Returns:
            Optional[str]: The winner of the game, or None if no winner yet.
        """
        return self._winner
    
    def set_winner(self, winner: str) -> None:
        """
        Set the winner of the game.
        
        Args:
            winner (str): The name or identifier of the winning player/team.
        """
        self._winner = winner