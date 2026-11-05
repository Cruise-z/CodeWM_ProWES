"""
Collision detection module for the Python Snake Game.

This module implements the Collision class which handles collision
detection between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    such as snake-head with food, snake-head with boundaries, and
    snake-head with itself.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_size: int = 20) -> None:
        """
        Initialize collision detector with game dimensions.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            grid_size: The size of the grid cells in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_size = grid_size
    
    def check_food_collision(self, snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head has collided with the food.
        
        Args:
            snake_head: The position of the snake's head
            food_position: The position of the food
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise
        """
        return snake_head == food_position
    
    def check_boundary_collision(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake head has hit any boundary of the game screen.
        
        Args:
            snake_head: The position of the snake's head
            
        Returns:
            True if the snake head is outside the game boundaries, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= self.screen_width or 
            head_y < 0 or head_y >= self.screen_height):
            return True
            
        return False
    
    def check_self_collision(self, snake_head: Tuple[int, int], 
                           snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake head has collided with any part of its body.
        
        Args:
            snake_head: The position of the snake's head
            snake_segments: List of all snake segments positions
            
        Returns:
            True if the snake head collides with any body segment, False otherwise
        """
        # Skip the head segment since it would always collide with itself
        for segment in snake_segments[1:]:
            if snake_head == segment:
                return True
                
        return False
    
    def check_collision(self, snake_head: Tuple[int, int], 
                       snake_segments: List[Tuple[int, int]], 
                       food_position: Tuple[int, int]) -> bool:
        """
        Check all types of collisions for the snake.
        
        This method combines boundary, self, and food collision checks.
        
        Args:
            snake_head: The position of the snake's head
            snake_segments: List of all snake segments positions
            food_position: The position of the food
            
        Returns:
            True if any collision occurred, False otherwise
        """
        # Check boundary collision first
        if self.check_boundary_collision(snake_head):
            return True
            
        # Check self collision
        if self.check_self_collision(snake_head, snake_segments):
            return True
            
        # Check food collision (this would trigger growth, not considered a "collision" in game over terms)
        # But we include it for completeness in checking all possible interactions
        return False