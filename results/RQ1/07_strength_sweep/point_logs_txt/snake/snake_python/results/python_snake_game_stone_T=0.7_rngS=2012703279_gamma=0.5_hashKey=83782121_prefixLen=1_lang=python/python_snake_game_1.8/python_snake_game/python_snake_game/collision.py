"""
Collision detection module for the Python Snake Game.

This module implements the Collision class which handles collision checks
between the snake and various game elements.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the game.
    
    Provides methods to check collisions between the snake and food,
    as well as between the snake and the boundaries/walls.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 grid_size: int = 20) -> None:
        """
        Initialize collision detector with game dimensions.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_size: Size of the grid cells in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_size = grid_size

    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check
            food: The Food object to check
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        snake_head = snake.head
        food_position = food.get_position()
        
        return snake_head == food_position

    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake's head has hit any wall.
        
        Args:
            snake: The Snake object to check
            
        Returns:
            True if snake head hits a wall, False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the screen boundaries
        return (head_x < 0 or head_x >= self.screen_width or 
                head_y < 0 or head_y >= self.screen_height)

    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check
            
        Returns:
            True if snake head collides with any body segment, False otherwise
        """
        snake_head = snake.head
        segments = snake.get_segments()
        
        # Skip checking the head against itself
        body_segments = segments[1:]
        
        return snake_head in body_segments