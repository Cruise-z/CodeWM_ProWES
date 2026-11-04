"""
Snake entity implementation for the Python Snake Game.

This module defines the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple


class Snake:
    """Represents the snake in the game."""
    
    def __init__(self, initial_position: List[Tuple[int, int]] = None):
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: List of (x, y) tuples representing snake segments.
                              Defaults to a horizontal line of 3 segments.
        """
        if initial_position is None:
            # Default initial position: horizontal line at center
            self._segments = [(5, 10), (4, 10), (3, 10)]
        else:
            self._segments = initial_position[:]
            
        # Direction: (dx, dy) where dx=1 means right, dx=-1 means left, 
        # dy=1 means down, dy=-1 means up
        self._direction = (1, 0)  # Start moving right
        
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get the current segments of the snake.
        
        Returns:
            List of (x, y) tuples representing each segment position.
        """
        return self._segments[:]
        
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            Tuple (x, y) representing the head position.
        """
        return self._segments[0]
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and all other
        segments follow the previous segment's position.
        """
        if not self._segments:
            return
            
        # Calculate new head position based on current direction
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Shift all segments: remove tail, add new head
        self._segments = [new_head] + self._segments[:-1]
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the same position as the current tail,
        effectively increasing the snake length.
        """
        if not self._segments:
            return
            
        # Add new segment at the position of the current tail
        tail = self._segments[-1]
        self._segments.append(tail)
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: Tuple (dx, dy) representing the new direction.
                          Valid values are (-1, 0), (1, 0), (0, -1), (0, 1).
        """
        # Prevent 180-degree turns (can't reverse into itself)
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction