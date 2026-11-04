"""
Snake entity implementation for the Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import List, Tuple
from pygame import Vector2


class Snake:
    """
    Represents the snake in the Snake Game.
    
    The snake is composed of multiple segments and can move in four directions:
    up, down, left, right. It grows when it eats food and can collide with itself.
    """
    
    def __init__(self, initial_position: Tuple[int, int] = (10, 10), 
                 initial_direction: Tuple[int, int] = (1, 0)) -> None:
        """
        Initialize the Snake with an initial position and direction.
        
        Args:
            initial_position: The starting position of the snake's head (x, y).
            initial_direction: The initial movement direction (dx, dy).
        """
        self._segments: List[Vector2] = [Vector2(initial_position)]
        self._direction: Vector2 = Vector2(initial_direction)
        self._grow_pending: bool = False
        
    @property
    def head(self) -> Vector2:
        """
        Get the position of the snake's head.
        
        Returns:
            Vector2: The current position of the snake's head.
        """
        return self._segments[0]
    
    @property
    def segments(self) -> List[Vector2]:
        """
        Get all segments of the snake.
        
        Returns:
            List[Vector2]: All positions of the snake segments.
        """
        return self._segments.copy()
    
    @property
    def direction(self) -> Vector2:
        """
        Get the current moving direction of the snake.
        
        Returns:
            Vector2: The direction vector (dx, dy).
        """
        return self._direction.copy()
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The method updates the position of each segment, with the head moving
        according to the current direction, and other segments following the head.
        """
        if not self._segments:
            return
            
        # Calculate new head position
        new_head = self._segments[0] + self._direction
        
        # Insert new head at the beginning
        self._segments.insert(0, new_head)
        
        # Remove tail if no growth is pending
        if not self._grow_pending:
            self._segments.pop()
        else:
            # Reset growth flag when growth is applied
            self._grow_pending = False
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The growth is deferred until the next move operation to ensure
        consistent behavior during game loop processing.
        """
        self._grow_pending = True
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's moving direction.
        
        Args:
            new_direction: The new direction as a tuple (dx, dy).
            
        Note:
            The direction cannot be changed to the opposite of the current
            direction (e.g., from right to left) to prevent immediate self-collision.
        """
        # Prevent reversing into itself
        if new_direction != (-self._direction.x, -self._direction.y):
            self._direction = Vector2(new_direction)
    
    def collides_with_self(self) -> bool:
        """
        Check if the snake's head collides with any of its own segments.
        
        Returns:
            bool: True if collision detected, False otherwise.
        """
        if len(self._segments) < 2:
            return False
            
        head = self._segments[0]
        # Check if head position matches any body segment
        for segment in self._segments[1:]:
            if segment == head:
                return True
        return False