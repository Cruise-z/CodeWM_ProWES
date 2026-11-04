"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection for the snake game.
    
    This class provides methods to check various types of collisions
    including boundary collisions, self-collisions, and food collisions.
    """
    
    def __init__(self, screen_width: int, screen_height: int, grid_size: int = 20):
        """
        Initialize collision detector with game dimensions.
        
        Args:
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            grid_size: The size of the grid cells (default: 20)
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._grid_size = grid_size
    
    def check_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake object to check
            
        Returns:
            True if snake head hits the boundary, False otherwise
        """
        head_x, head_y = snake.get_position()
        
        # Check if head position is outside the screen boundaries
        if (head_x < 0 or head_x >= self._screen_width or 
            head_y < 0 or head_y >= self._screen_height):
            return True
            
        return False
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check
            
        Returns:
            True if snake head collides with its own body, False otherwise
        """
        return snake.check_collision_with_self()
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The Snake object
            food: The Food object
            
        Returns:
            True if snake head position matches food position, False otherwise
        """
        snake_head = snake.get_position()
        return food.is_eaten(snake_head)
    
    def check_collisions(self, snake: Snake, food: Food) -> List[str]:
        """
        Check all possible collisions and return a list of collision types.
        
        Args:
            snake: The Snake object to check
            food: The Food object to check
            
        Returns:
            List of collision type strings ('boundary', 'self', 'food') that occurred
        """
        collisions = []
        
        if self.check_boundary_collision(snake):
            collisions.append('boundary')
            
        if self.check_self_collision(snake):
            collisions.append('self')
            
        if self.check_food_collision(snake, food):
            collisions.append('food')
            
        return collisions