"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    including snake-wall, snake-self, and snake-food collisions.
    """
    
    def __init__(self, screen_width: int, screen_height: int, segment_size: int = 20) -> None:
        """
        Initialize the Collision detector with game dimensions.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each grid segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
    
    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The snake object to check for wall collision
            
        Returns:
            True if the snake's head has hit a boundary, False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= self.screen_width or 
            head_y < 0 or head_y >= self.screen_height):
            return True
        return False
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check for self collision
            
        Returns:
            True if the snake has collided with itself, False otherwise
        """
        return snake.collides_with_self()
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The snake object to check for food collision
            food: The food object to check for collision
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise
        """
        head_x, head_y = snake.head
        food_x, food_y = food.get_position()
        
        # Check if snake head position matches food position
        return head_x == food_x and head_y == food_y
    
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check all types of collisions for the current game state.
        
        Args:
            snake: The snake object to check for collisions
            food: The food object to check for collisions
            
        Returns:
            True if any collision occurred, False otherwise
        """
        return (self.check_wall_collision(snake) or 
                self.check_self_collision(snake) or 
                self.check_food_collision(snake, food))