"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    including snake-body collisions, boundary collisions, and food consumption.
    """

    def __init__(self, board_width: int = 800, board_height: int = 600):
        """
        Initialize the collision detector with board dimensions.
        
        Args:
            board_width: The width of the game board
            board_height: The height of the game board
        """
        self._board_width = board_width
        self._board_height = board_height

    def check_boundary_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head has collided with the game boundaries.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            
        Returns:
            True if collision with boundary occurred, False otherwise
        """
        x, y = head_position
        
        # Check if head is outside the board boundaries
        if (x < 0 or x >= self._board_width or 
            y < 0 or y >= self._board_height):
            return True
            
        return False

    def check_self_collision(self, head_position: Tuple[int, int], 
                           segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            segments: List of all snake segment positions
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        # Skip checking the head against itself
        for i, segment in enumerate(segments):
            if i == 0:
                continue  # Skip head position
                
            if segment == head_position:
                return True
                
        return False

    def check_food_collision(self, head_position: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head has collided with the food.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            food_position: The (x, y) coordinates of the food
            
        Returns:
            True if collision with food occurred, False otherwise
        """
        return head_position == food_position