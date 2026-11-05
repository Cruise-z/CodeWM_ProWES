"""
Collision detection module for the Python Snake Game.

This module contains the Collision class which provides methods for
checking collisions between game entities.
"""

from typing import List, Tuple


class Collision:
    """
    Provides collision detection functionality for the Snake game.
    
    This class encapsulates all collision-related logic, including
    checking if a position collides with a list of positions.
    """

    def check_collision(self, position: Tuple[int, int], other_positions: List[Tuple[int, int]]) -> bool:
        """
        Check if a given position collides with any position in a list.
        
        Args:
            position: The (x, y) position to check for collision.
            other_positions: A list of (x, y) positions to check against.
            
        Returns:
            True if the position collides with any position in other_positions,
            False otherwise.
        """
        return position in other_positions