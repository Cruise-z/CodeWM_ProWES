"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    including snake-body collisions, boundary collisions, and food consumption.
    """

    def __init__(self, board_width: int = 800, board_height: int = 600):
        """
        Initialize the collision detector with board dimensions.
        
        Args:
            board_width: The width of the game board
            board_height: The height of the game board
        """
        self._board_width = board_width
        self._board_height = board_height

    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for collisions and determine the game status.
        
        Args:
            snake: The snake object to check collisions for
            food: The food object to check for consumption
            
        Returns:
            str: The collision status ("NONE", "FOOD", "BOUNDARY", "SELF")
        """
        # Check if snake ate food
        if self._check_food_consumption(snake, food):
            return "FOOD"
            
        # Check if snake hit boundary
        if self._check_boundary_collision(snake):
            return "BOUNDARY"
            
        # Check if snake collided with itself
        if self._check_self_collision(snake):
            return "SELF"
            
        return "NONE"

    def _check_food_consumption(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has consumed the food.
        
        Args:
            snake: The snake object
            food: The food object
            
        Returns:
            bool: True if food is consumed, False otherwise
        """
        return snake.head == food.position

    def _check_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has hit the game boundary.
        
        Args:
            snake: The snake object
            
        Returns:
            bool: True if collision with boundary occurs, False otherwise
        """
        head_x, head_y = snake.head
        
        return (
            head_x < 0 or 
            head_x >= self._board_width or 
            head_y < 0 or 
            head_y >= self._board_height
        )

    def _check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object
            
        Returns:
            bool: True if self-collision occurs, False otherwise
        """
        # Check if head collides with any body segment
        head = snake.head
        segments = snake.segments[1:]  # Exclude head from body segments
        
        return head in segments