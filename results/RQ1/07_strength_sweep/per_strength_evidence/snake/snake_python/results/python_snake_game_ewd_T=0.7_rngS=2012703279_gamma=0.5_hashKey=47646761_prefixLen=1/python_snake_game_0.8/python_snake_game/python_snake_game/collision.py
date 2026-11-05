"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check for collisions between the snake,
    food, and game boundaries. It encapsulates all the collision logic
    to keep the game orchestration clean and focused.
    """
    
    def __init__(self, grid_size: Tuple[int, int], 
                 segment_size: int = 20) -> None:
        """
        Initialize the collision detector with game grid parameters.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The size of each grid segment in pixels
        """
        self.grid_width, self.grid_height = grid_size
        self.segment_size = segment_size
    
    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with any wall boundary.
        
        Args:
            snake: The snake object to check for wall collision
            
        Returns:
            True if the snake's head has hit a wall, False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the game boundaries
        return (head_x < 0 or head_x >= self.grid_width or 
                head_y < 0 or head_y >= self.grid_height)
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check for self collision
            
        Returns:
            True if the snake's head has collided with any body segment, 
            False otherwise
        """
        head = snake.head
        
        # Check if head collides with any body segment (skip the head itself)
        for segment in snake.get_segments()[1:]:
            if head == segment:
                return True
        return False
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The snake object to check for food collision
            food: The food object to check for collision
            
        Returns:
            True if the snake's head has collided with the food, False otherwise
        """
        return snake.head == food.get_position()