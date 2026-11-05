"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple


class Collision:
    """
    Handles collision detection in the Snake game.
    
    Provides methods to check various types of collisions including
    boundary collisions, self-collisions, and food collisions.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the collision detector with grid dimensions.
        
        Args:
            grid_size: The dimensions of the game grid (width, height).
        """
        self._grid_size = grid_size
    
    def check_boundary_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if a given position is outside the game boundaries.
        
        Args:
            position: Position to check (x, y).
            
        Returns:
            True if the position is outside the grid boundaries, False otherwise.
        """
        x, y = position
        width, height = self._grid_size
        
        return x < 0 or x >= width or y < 0 or y >= height
    
    def check_self_collision(self, snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check for self-collision.
            
        Returns:
            True if the snake collides with itself, False otherwise.
        """
        return snake.is_self_collision()
    
    def check_food_collision(self, snake_head: Tuple[int, int], food) -> bool:
        """
        Check if the snake head has collided with the food.
        
        Args:
            snake_head: The current head position of the snake.
            food: The Food object to check against.
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise.
        """
        return food.is_eaten(snake_head)
    
    def check_collision(self, snake, food) -> bool:
        """
        Check if any collision has occurred in the game.
        
        This method combines boundary collision, self-collision, and food collision checks.
        
        Args:
            snake: The Snake object to check for collisions.
            food: The Food object to check against.
            
        Returns:
            True if any collision has occurred, False otherwise.
        """
        # Check boundary collision
        if self.check_boundary_collision(snake.head):
            return True
            
        # Check self collision
        if self.check_self_collision(snake):
            return True
            
        # Check food collision
        if self.check_food_collision(snake.head, food):
            return True
            
        return False