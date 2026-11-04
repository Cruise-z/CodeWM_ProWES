"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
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

    def __init__(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize a new Collision instance.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The size of each grid segment in pixels
        """
        self.grid_size = grid_size
        self.segment_size = segment_size

    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has collided with the food.
        
        Args:
            snake: The Snake object to check collision for
            food: The Food object to check collision with
            
        Returns:
            True if the snake's head collides with the food, False otherwise
        """
        return snake.head == food.get_position()

    def check_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundary.
        
        Args:
            snake: The Snake object to check collision for
            
        Returns:
            True if the snake's head is outside the game boundaries, False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the grid boundaries
        return (head_x < 0 or head_x >= self.grid_size[0] or 
                head_y < 0 or head_y >= self.grid_size[1])

    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check collision for
            
        Returns:
            True if the snake's head collides with any of its body segments, False otherwise
        """
        # Check if head collides with any segment except the head itself
        head = snake.head
        segments = snake.get_positions()[1:]  # Exclude head segment
        
        return head in segments