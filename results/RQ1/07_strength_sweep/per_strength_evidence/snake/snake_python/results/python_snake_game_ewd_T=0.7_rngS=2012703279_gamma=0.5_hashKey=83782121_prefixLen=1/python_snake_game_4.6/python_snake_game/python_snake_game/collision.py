"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    such as snake-self collision, boundary collision, and food collision.
    """

    def __init__(self, grid_width: int = 50, grid_height: int = 50):
        """
        Initialize the collision detector with game grid dimensions.
        
        Args:
            grid_width: The width of the game grid in cells
            grid_height: The height of the game grid in cells
        """
        self._grid_width = grid_width
        self._grid_height = grid_height

    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check
            
        Returns:
            True if the snake has collided with itself, False otherwise
        """
        if not snake.segments:
            return False
            
        # Get the snake's head position
        head = snake.head
        
        # Check if head collides with any body segment
        # Skip the first segment since it's the head itself
        for segment in snake.segments[1:]:
            if head == segment:
                return True
                
        return False

    def check_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The snake object to check
            
        Returns:
            True if the snake has collided with a boundary, False otherwise
        """
        if not snake.segments:
            return False
            
        head = snake.head
        
        # Check if head position is outside the grid boundaries
        head_x, head_y = head
        if (head_x < 0 or head_x >= self._grid_width or 
            head_y < 0 or head_y >= self._grid_height):
            return True
            
        return False

    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The snake object to check
            food: The food object to check
            
        Returns:
            True if the snake's head has collided with the food, False otherwise
        """
        if not snake.segments or food.is_eaten:
            return False
            
        return snake.head == food.position