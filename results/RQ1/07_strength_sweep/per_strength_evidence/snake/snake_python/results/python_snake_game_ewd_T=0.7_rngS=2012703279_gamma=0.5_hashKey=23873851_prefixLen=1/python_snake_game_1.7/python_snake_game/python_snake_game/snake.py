"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position management.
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
            # Default initial position: horizontal line of 3 segments
            self._segments = [(5, 5), (4, 5), (3, 5)]
        else:
            self._segments = initial_position[:]
            
        # Direction: (dx, dy) where dx and dy are -1, 0, or 1
        self._direction = (1, 0)  # Start moving right
        
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get the current segments of the snake.
        
        Returns:
            List of (x, y) tuples representing snake segments.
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
        
        The head moves according to the current direction,
        and the tail segment is removed.
        """
        if not self._segments:
            return
            
        # Calculate new head position
        head_x, head_y = self._segments[0]
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Add new head and remove tail
        self._segments.insert(0, new_head)
        self._segments.pop()
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the same position as the current tail.
        """
        if not self._segments:
            return
            
        # Add new segment at the tail position
        tail = self._segments[-1]
        self._segments.append(tail)
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: Tuple (dx, dy) representing the new direction.
                          Should be one of (-1, 0), (1, 0), (0, -1), (0, 1).
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
    
    def reset(self, initial_position: List[Tuple[int, int]] = None) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: New initial position for the snake.
                             If None, uses default starting position.
        """
        if initial_position is None:
            # Default initial position: horizontal line of 3 segments
            self._segments = [(5, 5), (4, 5), (3, 5)]
        else:
            self._segments = initial_position[:]
            
        # Reset direction to right
        self._direction = (1, 0)