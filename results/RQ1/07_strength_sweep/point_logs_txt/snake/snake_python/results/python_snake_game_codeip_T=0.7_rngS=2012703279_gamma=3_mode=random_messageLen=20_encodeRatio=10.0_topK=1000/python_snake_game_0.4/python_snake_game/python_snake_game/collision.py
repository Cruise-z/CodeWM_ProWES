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
    that can occur during gameplay, such as snake self-collision,
    food consumption, and boundary collisions.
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
        Check if the snake has collided with itself or gone out of bounds.
        
        Args:
            snake: The snake object to check for collisions.
            food: The food object for potential food collision checking.
            
        Returns:
            bool: True if a collision occurred, False otherwise.
        """
        # Check if snake head hits the boundary
        head_x, head_y = snake.head
        if (head_x < 0 or head_x >= self._grid_width or 
            head_y < 0 or head_y >= self._grid_height):
            return True
        
        # Check if snake head collides with its own body
        collision_positions = snake.get_collision_positions()
        if snake.head in collision_positions:
            return True
        
        return False
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The snake object.
            food: The food object.
            
        Returns:
            bool: True if the snake's head is at the same position as the food, False otherwise.
        """
        return snake.head == food.position