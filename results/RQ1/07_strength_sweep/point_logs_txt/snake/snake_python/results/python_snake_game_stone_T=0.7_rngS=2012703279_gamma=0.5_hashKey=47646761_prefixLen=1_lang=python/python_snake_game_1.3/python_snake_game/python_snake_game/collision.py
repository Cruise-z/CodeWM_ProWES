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
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-food collisions
    and snake-boundary collisions.
    """
    
    def __init__(self, board_width: int = 800, board_height: int = 600):
        """
        Initialize the collision detector with board dimensions.
        
        Args:
            board_width: Width of the game board in pixels.
            board_height: Height of the game board in pixels.
        """
        self._board_width = board_width
        self._board_height = board_height
    
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has collided with the food.
        
        Args:
            snake: The Snake object to check collision for.
            food: The Food object to check collision with.
            
        Returns:
            True if the snake's head collides with the food, False otherwise.
        """
        snake_head = snake.head
        food_position = food.position
        
        # Simple point-to-point collision check
        return snake_head == food_position
    
    def check_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake object to check boundary collision for.
            
        Returns:
            True if the snake's head is outside the game board boundaries,
            False otherwise.
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the board boundaries
        return (head_x < 0 or head_x >= self._board_width or 
                head_y < 0 or head_y >= self._board_height)
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check self collision for.
            
        Returns:
            True if the snake's head collides with any of its body segments,
            False otherwise.
        """
        return snake.check_collision_with_self()