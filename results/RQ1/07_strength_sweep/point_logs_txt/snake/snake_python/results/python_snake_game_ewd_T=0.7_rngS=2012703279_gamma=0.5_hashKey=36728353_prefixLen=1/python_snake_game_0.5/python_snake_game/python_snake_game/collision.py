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
    Handles collision detection in the game.
    
    This class provides methods to check various types of collisions
    such as snake-food, snake-boundary, and snake-self collisions.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 grid_size: int = 20) -> None:
        """
        Initialize the Collision handler with game parameters.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            grid_size: The size of each grid cell in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_size = grid_size
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The Snake object to check collision for
            food: The Food object to check collision with
            
        Returns:
            True if the snake's head position matches the food position,
            False otherwise
        """
        snake_head = snake.get_head_position()
        food_position = food.get_position()
        return snake_head == food_position
    
    def check_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has hit any of the game boundaries.
        
        Args:
            snake: The Snake object to check collision for
            
        Returns:
            True if the snake's head is outside the game boundaries,
            False otherwise
        """
        head_x, head_y = snake.get_head_position()
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= self.screen_width or 
            head_y < 0 or head_y >= self.screen_height):
            return True
        return False
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check collision for
            
        Returns:
            True if the snake's head collides with any of its body segments,
            False otherwise
        """
        return snake.check_self_collision()
    
    def check_game_over(self, snake: Snake) -> bool:
        """
        Check if the game is over due to any collision.
        
        Args:
            snake: The Snake object to check collision for
            
        Returns:
            True if any game-over condition is met, False otherwise
        """
        return (self.check_boundary_collision(snake) or 
                self.check_self_collision(snake))