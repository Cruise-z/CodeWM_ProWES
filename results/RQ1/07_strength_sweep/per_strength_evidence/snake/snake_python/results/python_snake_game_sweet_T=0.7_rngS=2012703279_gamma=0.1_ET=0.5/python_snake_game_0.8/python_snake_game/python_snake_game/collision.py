"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-food collisions,
    snake-boundary collisions, and snake-self collisions.
    """
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the collision detector with game grid dimensions.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has collided with the food.
        
        Args:
            snake: The Snake object to check collision for.
            food: The Food object to check collision with.
            
        Returns:
            True if the snake's head collides with the food, False otherwise.
        """
        return snake.head == food.position
    
    def check_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundary.
        
        Args:
            snake: The Snake object to check collision for.
            
        Returns:
            True if the snake's head is outside the game grid boundaries,
            False otherwise.
        """
        head_x, head_y = snake.head
        
        return (head_x < 0 or head_x >= self._grid_width or 
                head_y < 0 or head_y >= self._grid_height)
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check collision for.
            
        Returns:
            True if the snake's head collides with any of its body segments,
            False otherwise.
        """
        return snake.collides_with_self()
    
    def check_game_over(self, snake: Snake) -> bool:
        """
        Check if the game is over due to any collision.
        
        A game is over if the snake collides with the boundary or with itself.
        
        Args:
            snake: The Snake object to check game over conditions for.
            
        Returns:
            True if the game is over, False otherwise.
        """
        return (self.check_boundary_collision(snake) or 
                self.check_self_collision(snake))