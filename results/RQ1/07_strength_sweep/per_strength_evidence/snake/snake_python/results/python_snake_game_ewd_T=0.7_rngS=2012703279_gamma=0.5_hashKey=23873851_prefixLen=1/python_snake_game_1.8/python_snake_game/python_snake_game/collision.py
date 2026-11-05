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
        Initialize the Collision handler with game grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height

    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with any wall.
        
        Args:
            snake: The Snake instance to check for wall collision.
            
        Returns:
            True if the snake's head has collided with a wall, False otherwise.
        """
        head = snake.head
        head_x, head_y = head
        
        # Check if head is outside the grid boundaries
        return (head_x < 0 or head_x >= self._grid_width or 
                head_y < 0 or head_y >= self._grid_height)

    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check for self collision.
            
        Returns:
            True if the snake has collided with itself, False otherwise.
        """
        return snake.is_colliding_with_self()

    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The Snake instance to check for food collision.
            food: The Food instance to check against.
            
        Returns:
            True if the snake's head has collided with the food, False otherwise.
        """
        return food.is_eaten_by_snake(snake.head)