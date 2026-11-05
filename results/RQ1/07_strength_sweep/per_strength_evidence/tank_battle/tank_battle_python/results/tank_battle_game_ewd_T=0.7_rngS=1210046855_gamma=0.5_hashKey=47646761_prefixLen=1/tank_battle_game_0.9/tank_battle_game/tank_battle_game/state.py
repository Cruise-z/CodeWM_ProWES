"""
Game state update module for the tank battle game.

This module implements the game state management logic,
including tracking game status and updating game conditions.
"""

from typing import List, Tuple


class State:
    """
    Game state class for managing the overall game conditions and status.
    
    This class encapsulates the game's current state, including whether
    the game is running, scores, and other game-related information.
    """

    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._running = True
        self._score = 0
        self._tank_positions: List[Tuple[float, float]] = []
        self._projectile_positions: List[Tuple[float, float]] = []

    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method should be called each frame to update game state
        variables like scores, positions, and game status.
        """
        # In a more complex implementation, this might:
        # - Update scores
        # - Track positions of all game objects
        # - Check win/lose conditions
        # For now, we'll just update the tracked positions
        pass

    def is_running(self) -> bool:
        """
        Check if the game is currently running.
        
        Returns:
            True if the game is running, False otherwise
        """
        return self._running

    def set_running(self, running: bool) -> None:
        """
        Set the game running status.
        
        Args:
            running: True to indicate the game should continue running,
                     False to stop the game
        """
        self._running = running

    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current game score
        """
        return self._score

    def add_score(self, points: int) -> None:
        """
        Add points to the current game score.
        
        Args:
            points: Number of points to add to the score
        """
        self._score += points

    def get_tank_positions(self) -> List[Tuple[float, float]]:
        """
        Get the list of current tank positions.
        
        Returns:
            List of (x, y) tuples representing tank positions
        """
        return self._tank_positions

    def get_projectile_positions(self) -> List[Tuple[float, float]]:
        """
        Get the list of current projectile positions.
        
        Returns:
            List of (x, y) tuples representing projectile positions
        """
        return self._projectile_positions

    def update_positions(self, tank_positions: List[Tuple[float, float]], 
                        projectile_positions: List[Tuple[float, float]]) -> None:
        """
        Update the tracked positions of tanks and projectiles.
        
        Args:
            tank_positions: List of (x, y) tuples representing tank positions
            projectile_positions: List of (x, y) tuples representing projectile positions
        """
        self._tank_positions = tank_positions
        self._projectile_positions = projectile_positions