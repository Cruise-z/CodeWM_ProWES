"""
Collision detection module for the Snake Game.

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
    including food collection, boundary crossing, and self-collision.
    """
    
    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize the Collision handler with game dimensions.
        
        Args:
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check
            food: The Food object to check
            
        Returns:
            True if snake head is at the same position as food, False otherwise
        """
        snake_head = snake.get_head_position()
        food_position = food.get_position()
        return snake_head == food_position
    
    def check_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake object to check
            
        Returns:
            True if snake head is outside the game boundaries, False otherwise
        """
        head_x, head_y = snake.get_head_position()
        
        # Check if head is outside the grid boundaries
        return (
            head_x < 0 or 
            head_x >= self.grid_width * self.segment_size or
            head_y < 0 or 
            head_y >= self.grid_height * self.segment_size
        )
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check
            
        Returns:
            True if snake head collides with any body segment, False otherwise
        """
        return snake.check_self_collision()
    
    def check_game_over(self, snake: Snake) -> bool:
        """
        Check if the game should end due to collision.
        
        Args:
            snake: The Snake object to check
            
        Returns:
            True if game over condition is met, False otherwise
        """
        return (
            self.check_boundary_collision(snake) or 
            self.check_self_collision(snake)
        )