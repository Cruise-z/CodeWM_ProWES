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
    including snake-body collisions, boundary collisions, and food consumption.
    """

    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the Collision handler with game grid dimensions.
        
        Args:
            grid_width: The width of the game grid.
            grid_height: The height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height

    def check_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The snake object to check for boundary collision.
            
        Returns:
            True if the snake's head has collided with a boundary, False otherwise.
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the grid boundaries
        return (head_x < 0 or head_x >= self._grid_width or 
                head_y < 0 or head_y >= self._grid_height)

    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check for self collision.
            
        Returns:
            True if the snake's head has collided with any of its body segments, False otherwise.
        """
        head = snake.head
        segments = snake.segments
        
        # Check if head collides with any body segment (excluding head itself)
        for segment in segments[1:]:
            if head == segment:
                return True
        return False

    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has consumed the food.
        
        Args:
            snake: The snake object to check for food collision.
            food: The food object to check for collision.
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise.
        """
        return snake.head == food.position