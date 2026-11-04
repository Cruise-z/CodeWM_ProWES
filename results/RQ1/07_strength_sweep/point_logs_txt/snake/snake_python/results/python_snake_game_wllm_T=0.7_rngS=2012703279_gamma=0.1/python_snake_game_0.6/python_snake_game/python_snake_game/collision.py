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
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as wall collisions, self-collisions,
    and food collisions.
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
    
    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake's head has collided with any wall.
        
        Args:
            snake: The Snake object to check for wall collision.
            
        Returns:
            Boolean indicating whether a wall collision occurred.
        """
        head_x, head_y = snake.head
        
        # Check if head position is outside the grid boundaries
        return (head_x < 0 or head_x >= self._grid_width or 
                head_y < 0 or head_y >= self._grid_height)
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check for self collision.
            
        Returns:
            Boolean indicating whether a self collision occurred.
        """
        return snake.is_colliding_with_self()
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check for food collision.
            food: The Food object to check for collision.
            
        Returns:
            Boolean indicating whether a food collision occurred.
        """
        return snake.head == food.position
    
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check all possible collisions for the current game state.
        
        This method combines all collision checks into a single call.
        
        Args:
            snake: The Snake object to check for collisions.
            food: The Food object to check for collisions.
            
        Returns:
            Boolean indicating whether any collision occurred.
        """
        return (self.check_wall_collision(snake) or 
                self.check_self_collision(snake) or 
                self.check_food_collision(snake, food))