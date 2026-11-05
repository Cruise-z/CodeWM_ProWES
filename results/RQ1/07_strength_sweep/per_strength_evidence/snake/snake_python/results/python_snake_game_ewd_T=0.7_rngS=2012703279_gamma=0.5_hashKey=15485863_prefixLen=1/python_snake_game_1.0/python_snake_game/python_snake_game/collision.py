"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between game entities.
"""

from typing import List, Tuple


class Collision:
    """
    Handles collision detection logic for the Snake Game.
    
    This class provides methods to check if collisions occur between
    game entities like the snake's head and food, or the snake's head
    and its own body.
    """
    
    def check_collision(self, position: Tuple[int, int], body: List[Tuple[int, int]]) -> bool:
        """
        Check if a given position collides with any segment of the snake's body.
        
        Args:
            position: The position to check for collision.
            body: List of (x, y) positions representing the snake's body segments.
            
        Returns:
            True if there is a collision, False otherwise.
        """
        # Check if the position matches any body segment
        return position in body