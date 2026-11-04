"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake and various game elements.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check for collisions between the snake
    and food items, as well as between the snake and the game boundaries.
    """

    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the collision detector with game grid dimensions.
        
        Args:
            grid_width: Number of cells horizontally in the game grid
            grid_height: Number of cells vertically in the game grid
        """
        self._grid_width = grid_width
        self._grid_height = grid_height

    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has collided with the food.
        
        Args:
            snake: The Snake instance to check collision for
            food: The Food instance to check collision with
            
        Returns:
            True if the snake's head collides with the food, False otherwise
        """
        return snake.head == food.position

    def check_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check collision for
            
        Returns:
            True if the snake's head is outside the game boundaries, False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the grid boundaries
        return (
            head_x < 0 or 
            head_x >= self._grid_width or 
            head_y < 0 or 
            head_y >= self._grid_height
        )

    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check collision for
            
        Returns:
            True if the snake's head collides with any of its body segments, False otherwise
        """
        head = snake.head
        segments = snake.segments
        
        # Check if head collides with any segment except the head itself
        for i, segment in enumerate(segments):
            if i == 0:
                continue  # Skip the head
            if head == segment:
                return True
                
        return False