"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Python Snake Game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and can collide with itself or the boundaries.
    """

    def __init__(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Initialize the snake with a given starting position.
        
        Args:
            initial_position: The x, y coordinates for the snake's head
        """
        self._segment_size = 20
        self._direction = (1, 0)  # Start moving right
        self._segments = [initial_position]
        self._growing = False
        
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get the current segments of the snake.
        
        Returns:
            A list of (x, y) tuples representing each segment's position
        """
        return self._segments.copy()
    
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            A tuple (x, y) representing the head position
        """
        return self._segments[0]
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of all segments based on the current direction.
        """
        if not self._segments:
            return
            
        # Calculate new head position
        head_x, head_y = self._segments[0]
        dx, dy = self._direction
        new_head = (head_x + dx * self._segment_size, head_y + dy * self._segment_size)
        
        # Update segments (move head and shift body)
        self._segments = [new_head] + self._segments[:-1]
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's direction if the new direction is not opposite to current.
        
        Args:
            new_direction: A tuple (dx, dy) representing the new movement direction
        """
        # Prevent 180-degree turns (can't reverse into itself)
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        This is called when the snake eats food.
        """
        if not self._segments:
            return
            
        # Add a new segment at the position of the last segment
        tail = self._segments[-1]
        self._segments.append(tail)
    
    def check_collision(self, bounds: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with itself or the boundaries.
        
        Args:
            bounds: A tuple (width, height) representing the game area size
            
        Returns:
            True if collision occurred, False otherwise
        """
        if not self._segments:
            return False
            
        head_x, head_y = self.head
        
        # Check boundary collision
        width, height = bounds
        if head_x < 0 or head_x >= width or head_y < 0 or head_y >= height:
            return True
            
        # Check self collision (skip the head)
        for segment in self._segments[1:]:
            if segment == self.head:
                return True
                
        return False