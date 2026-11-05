"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles various collision
checks between game entities such as snake and food.
"""

from typing import Tuple
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection logic for the Snake game.
    
    This class provides methods to check various types of collisions
    that occur during gameplay, such as snake-food collisions and
    snake-wall collisions.
    """
    
    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize a new Collision instance.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
    
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check collision for
            food: The Food instance to check collision with
            
        Returns:
            True if the snake's head is at the same position as the food,
            False otherwise
        """
        return snake.head == food.position
    
    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check collision for
            
        Returns:
            True if the snake's head is outside the game grid boundaries,
            False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside grid boundaries
        return (head_x < 0 or head_x >= self.grid_width * self.segment_size or
                head_y < 0 or head_y >= self.grid_height * self.segment_size)
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check collision for
            
        Returns:
            True if the snake's head has collided with any part of its body,
            False otherwise
        """
        return snake.check_self_collision()