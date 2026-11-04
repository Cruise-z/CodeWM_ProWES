"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple


class Snake:
    """
    Represents the snake in the Snake game.
    
    The snake is represented as a list of coordinates, where each coordinate
    represents a segment of the snake's body. The first element is the head
    of the snake.
    """
    
    def __init__(self, initial_position: List[Tuple[int, int]]):
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: List of (x, y) tuples representing the snake's
                              initial segments. The first tuple is the head.
        """
        self._segments = initial_position[:]
        self._direction = (1, 0)  # Start moving right
        
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            Tuple of (x, y) coordinates representing the head position.
        """
        return self._segments[0]
    
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            List of (x, y) coordinates representing all snake segments.
        """
        return self._segments[:]
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and all other
        segments follow the previous segment's position.
        """
        # Calculate new head position based on current direction
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Update segments: remove tail and add new head
        self._segments = [new_head] + self._segments[:-1]
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the same position as the current tail,
        effectively increasing the snake's length.
        """
        # Get the current tail position
        tail = self._segments[-1]
        
        # Add new segment at the tail position
        self._segments.append(tail)
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: Tuple of (dx, dy) representing the new direction.
                          Valid values are (-1, 0), (1, 0), (0, -1), (0, 1).
        """
        # Prevent 180-degree turns (can't go opposite to current direction)
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction