"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    including wall collisions, self-collisions, and food collisions.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the collision detector with grid dimensions.
        
        Args:
            grid_width: The width of the game grid.
            grid_height: The height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_wall_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the game boundary.
        
        Args:
            head_position: The current position of the snake's head.
            
        Returns:
            True if the head is outside the grid boundaries, False otherwise.
        """
        x, y = head_position
        return (x < 0 or x >= self._grid_width or 
                y < 0 or y >= self._grid_height)
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check for self-collision.
            
        Returns:
            True if the snake's head has collided with any body segment,
            False otherwise.
        """
        return snake.check_self_collision()
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object.
            food: The Food object.
            
        Returns:
            True if the snake's head is at the same position as the food,
            False otherwise.
        """
        head = snake.get_head()
        food_pos = food.get_position()
        return head == food_pos