"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    such as snake-food, snake-wall, and snake-self collisions.
    """
    
    def __init__(self, board_width: int, board_height: int) -> None:
        """
        Initialize the Collision handler with board dimensions.
        
        Args:
            board_width: The width of the game board
            board_height: The height of the game board
        """
        self._board_width: int = board_width
        self._board_height: int = board_height
    
    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for collisions between the snake and game elements.
        
        Args:
            snake: The snake object to check collisions for
            food: The food object to check collisions against
            
        Returns:
            A string indicating the type of collision:
            - "NONE" if no collision occurred
            - "FOOD" if snake ate food
            - "WALL" if snake hit a wall
            - "SELF" if snake collided with itself
        """
        # Check if snake ate food
        if snake.head == food.position:
            return "FOOD"
        
        # Check if snake hit a wall
        head_x, head_y = snake.head
        if (head_x < 0 or head_x >= self._board_width or 
            head_y < 0 or head_y >= self._board_height):
            return "WALL"
        
        # Check if snake collided with itself
        if snake.is_colliding_with_self():
            return "SELF"
        
        # No collision occurred
        return "NONE"