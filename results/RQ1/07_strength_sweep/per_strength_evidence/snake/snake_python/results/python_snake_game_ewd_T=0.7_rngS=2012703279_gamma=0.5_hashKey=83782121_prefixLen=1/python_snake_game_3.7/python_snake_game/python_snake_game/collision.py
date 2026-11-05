"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    including wall collisions, self-collisions, and food collisions.
    """

    def __init__(self, grid_width: int = 800, grid_height: int = 600, cell_size: int = 10):
        """
        Initialize the collision detector with game grid dimensions.
        
        Args:
            grid_width: Width of the game grid in pixels
            grid_height: Height of the game grid in pixels
            cell_size: Size of each grid cell in pixels
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size

    def check_wall_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the game boundaries.
        
        Args:
            head_position: The current position of the snake's head (x, y)
            
        Returns:
            True if collision with wall occurred, False otherwise
        """
        head_x, head_y = head_position
        
        # Check if head is outside the grid boundaries
        return (head_x < 0 or head_x >= self._grid_width or 
                head_y < 0 or head_y >= self._grid_height)

    def check_self_collision(self, head_position: Tuple[int, int], 
                           segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head has collided with its own body.
        
        Args:
            head_position: The current position of the snake's head (x, y)
            segments: List of all snake segment positions
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        # Skip the head segment since it would always match itself
        body_segments = segments[1:]
        
        return head_position in body_segments

    def check_food_collision(self, head_position: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            head_position: The current position of the snake's head (x, y)
            food_position: The current position of the food (x, y)
            
        Returns:
            True if collision with food occurred, False otherwise
        """
        return head_position == food_position