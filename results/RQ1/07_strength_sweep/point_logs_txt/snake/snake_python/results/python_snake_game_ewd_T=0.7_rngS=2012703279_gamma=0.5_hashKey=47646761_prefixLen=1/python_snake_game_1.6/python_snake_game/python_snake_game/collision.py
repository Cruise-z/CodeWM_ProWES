"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    including wall collisions, self-collisions, and food collisions.
    """
    
    def __init__(self, grid_width: int = 800, grid_height: int = 600, cell_size: int = 10):
        """
        Initialize collision detector with game grid dimensions.
        
        Args:
            grid_width: Width of the game grid in pixels
            grid_height: Height of the game grid in pixels
            cell_size: Size of each grid cell in pixels
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
    
    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake object to check for collisions
            
        Returns:
            bool: True if collision with wall occurred, False otherwise
        """
        head_x, head_y = snake.get_position()
        
        # Check if head position is outside the grid boundaries
        if (head_x < 0 or head_x >= self._grid_width or 
            head_y < 0 or head_y >= self._grid_height):
            return True
            
        return False
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check for collisions
            
        Returns:
            bool: True if collision with self occurred, False otherwise
        """
        head_position = snake.get_position()
        segments = snake.get_segments()
        
        # Check if head position matches any body segment (excluding head itself)
        for i, segment in enumerate(segments):
            if i == 0:
                continue  # Skip head position
                
            if segment == head_position:
                return True
                
        return False
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check for collision
            food: The Food object to check for collision
            
        Returns:
            bool: True if collision with food occurred, False otherwise
        """
        head_x, head_y = snake.get_position()
        food_x, food_y = food.get_position()
        
        # Simple pixel-perfect collision detection
        return (head_x == food_x and head_y == food_y)