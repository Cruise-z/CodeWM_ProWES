"""
Snake entity implementation for the Snake game.

This module contains the Snake class which handles snake movement,
growth, and position management.
"""

from typing import List, Tuple


class Snake:
    """
    Represents the snake in the Snake game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and can collide with itself or the game boundaries.
    """
    
    def __init__(self, initial_position: List[Tuple[int, int]] = None):
        """
        Initialize the Snake with an optional initial position.
        
        Args:
            initial_position: List of (x, y) tuples representing the snake segments.
                             Defaults to a horizontal line of 3 segments at (10, 10).
        """
        if initial_position is None:
            # Default initial snake position (horizontal line)
            self._segments = [(10, 10), (9, 10), (8, 10)]
        else:
            self._segments = initial_position[:]
            
        # Default direction is right
        self._direction = (1, 0)
        
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get the current segments of the snake.
        
        Returns:
            List of (x, y) tuples representing each segment of the snake.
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
        
    def move(self, boundary_width: int, boundary_height: int) -> bool:
        """
        Move the snake one step in its current direction.
        
        Args:
            boundary_width: Width of the game boundary.
            boundary_height: Height of the game boundary.
            
        Returns:
            bool: True if the move was successful, False if the snake hit a boundary.
        """
        if not self._segments:
            return False
            
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Check boundary collision
        if (new_head[0] < 0 or new_head[0] >= boundary_width or 
            new_head[1] < 0 or new_head[1] >= boundary_height):
            return False
            
        # Add new head
        self._segments.insert(0, new_head)
        
        # Remove tail (unless we're going to grow)
        self._segments.pop()
        
        return True
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        """
        if not self._segments:
            return
            
        # Add a new segment at the same position as the last segment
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
            
    def get_body_segments(self) -> List[Tuple[int, int]]:
        """
        Get all body segments except the head.
        
        Returns:
            List of (x, y) tuples representing the body segments.
        """
        return self._segments[1:]
        
    def reset(self, initial_position: List[Tuple[int, int]] = None) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: Optional new initial position for the snake.
        """
        if initial_position is None:
            # Default reset position
            self._segments = [(10, 10), (9, 10), (8, 10)]
        else:
            self._segments = initial_position[:]
            
        # Reset direction to right
        self._direction = (1, 0)