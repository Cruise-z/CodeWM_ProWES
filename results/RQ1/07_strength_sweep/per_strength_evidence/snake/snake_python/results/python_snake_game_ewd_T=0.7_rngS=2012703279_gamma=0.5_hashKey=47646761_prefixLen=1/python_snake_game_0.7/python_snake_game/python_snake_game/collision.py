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
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-food collisions,
    snake-boundary collisions, and snake-self collisions.
    """
    
    def __init__(self, grid_width: int, grid_height: int, 
                 segment_size: int = 20) -> None:
        """
        Initialize collision detector with game grid dimensions.
        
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
            snake: The snake object
            food: The food object
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        snake_head = snake.get_head_position()
        food_position = food.get_position()
        
        return snake_head == food_position
    
    def check_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundary.
        
        Args:
            snake: The snake object
            
        Returns:
            True if snake head collides with boundary, False otherwise
        """
        head_x, head_y = snake.get_head_position()
        
        # Check if head is outside the grid boundaries
        return (head_x < 0 or head_x >= self.grid_width * self.segment_size or
                head_y < 0 or head_y >= self.grid_height * self.segment_size)
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object
            
        Returns:
            True if snake collides with itself, False otherwise
        """
        return snake.collides_with_self()
    
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check all possible collisions for the current game state.
        
        This method combines all collision checks into a single call.
        
        Args:
            snake: The snake object
            food: The food object
            
        Returns:
            True if any collision occurred, False otherwise
        """
        return (self.check_food_collision(snake, food) or
                self.check_boundary_collision(snake) or
                self.check_self_collision(snake))