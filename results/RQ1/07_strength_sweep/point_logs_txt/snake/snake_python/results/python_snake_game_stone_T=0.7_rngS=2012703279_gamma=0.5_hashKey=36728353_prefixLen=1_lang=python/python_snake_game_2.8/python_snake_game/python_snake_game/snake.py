"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking within the game grid.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake entity in the game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and can collide with itself or the game boundaries.
    """

    def __init__(self, initial_position: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake's head (x, y)
            segment_size: The size of each snake segment in pixels
        """
        self._segment_size = segment_size
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        self._growth_pending: int = 0

    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            The x, y coordinates of the snake's head
        """
        return self._segments[0]

    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            A list of (x, y) coordinates representing each segment
        """
        return self._segments.copy()

    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the current direction.
        The head moves forward and the tail follows.
        """
        if not self._segments:
            return
            
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx * self._segment_size, head_y + dy * self._segment_size)
        
        # Add new head position
        self._segments.insert(0, new_head)
        
        # Remove tail if no growth is pending
        if self._growth_pending > 0:
            self._growth_pending -= 1
        else:
            self._segments.pop()

    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        This method should be called when the snake eats food.
        """
        self._growth_pending += 1

    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Prevents 180-degree turns (can't reverse into itself).
        
        Args:
            new_direction: The new direction as (dx, dy) tuple
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction

    def check_collision(self, boundaries: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with walls or itself.
        
        Args:
            boundaries: The (width, height) of the game area
            
        Returns:
            True if collision occurred, False otherwise
        """
        if not self._segments:
            return False
            
        head_x, head_y = self.head
        
        # Check wall collisions
        width, height = boundaries
        if (head_x < 0 or head_x >= width or 
            head_y < 0 or head_y >= height):
            return True
            
        # Check self collision (skip head comparison)
        head = self.head
        for segment in self._segments[1:]:
            if segment == head:
                return True
                
        return False