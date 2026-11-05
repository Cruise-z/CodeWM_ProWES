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
    
    This class provides methods to check for various types of collisions
    that can occur during gameplay, including snake-wall collisions,
    snake-self collisions, and snake-food collisions.
    """

    def __init__(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize a new Collision instance.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The size of each grid segment in pixels
        """
        self.grid_width, self.grid_height = grid_size
        self.segment_size = segment_size

    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The snake instance to check
            
        Returns:
            True if the snake has hit a wall, False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the grid boundaries
        if (head_x < 0 or head_x >= self.grid_width * self.segment_size or
            head_y < 0 or head_y >= self.grid_height * self.segment_size):
            return True
            
        return False

    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake instance to check
            
        Returns:
            True if the snake has collided with itself, False otherwise
        """
        # Get all snake positions
        positions = snake.get_positions()
        
        # Check if head collides with any body segment
        head = snake.head
        for i, pos in enumerate(positions):
            if i > 0 and pos == head:
                return True
                
        return False

    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The snake instance to check
            food: The food instance to check
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise
        """
        return snake.head == food.position