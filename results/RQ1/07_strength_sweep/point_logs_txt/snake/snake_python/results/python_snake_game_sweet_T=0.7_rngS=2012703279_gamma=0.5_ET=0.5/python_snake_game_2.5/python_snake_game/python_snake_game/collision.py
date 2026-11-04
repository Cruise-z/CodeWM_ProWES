"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection in the snake game."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize collision detector with grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has collided with the food.
        
        Args:
            snake: The snake object to check.
            food: The food object to check.
            
        Returns:
            bool: True if snake head collides with food, False otherwise.
        """
        return snake.head == food.position
    
    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundary.
        
        Args:
            snake: The snake object to check.
            
        Returns:
            bool: True if snake head hits boundary, False otherwise.
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the grid boundaries
        return (head_x < 0 or head_x >= self._grid_width or 
                head_y < 0 or head_y >= self._grid_height)
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check.
            
        Returns:
            bool: True if snake head collides with any body segment, False otherwise.
        """
        head = snake.head
        segments = snake.segments
        
        # Check if head position matches any body segment (excluding head itself)
        for i, segment in enumerate(segments):
            if i == 0:  # Skip head
                continue
            if segment == head:
                return True
                
        return False
    
    def check_game_over(self, snake: Snake) -> bool:
        """
        Check if the game is over due to any collision.
        
        Args:
            snake: The snake object to check.
            
        Returns:
            bool: True if game over conditions are met, False otherwise.
        """
        return (self.check_wall_collision(snake) or 
                self.check_self_collision(snake))