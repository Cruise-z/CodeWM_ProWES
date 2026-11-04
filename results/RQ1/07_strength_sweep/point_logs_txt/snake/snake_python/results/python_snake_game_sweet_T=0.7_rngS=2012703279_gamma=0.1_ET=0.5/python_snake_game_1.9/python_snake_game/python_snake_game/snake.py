"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
from collections import deque


class Snake:
    """Represents the snake in the game with its position and movement logic."""
    
    def __init__(self, initial_position: List[Tuple[int, int]] = None):
        """
        Initialize the snake with an optional initial position.
        
        Args:
            initial_position: List of (x, y) tuples representing the snake's body segments.
                              Defaults to a horizontal line of 3 segments at (5, 5).
        """
        if initial_position is None:
            # Default snake starting position (3 segments)
            self._body = deque([(5, 5), (4, 5), (3, 5)])
        else:
            self._body = deque(initial_position)
            
        # Direction the snake is currently moving
        self._direction = (1, 0)  # Moving right by default
        
    @property
    def body(self) -> deque:
        """
        Get the current body positions of the snake.
        
        Returns:
            deque: A deque containing (x, y) tuples of each segment position.
        """
        return self._body
    
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            Tuple[int, int]: The (x, y) coordinates of the head segment.
        """
        return self._body[0]
    
    def move(self, direction: Tuple[int, int]) -> None:
        """
        Move the snake in the specified direction.
        
        Args:
            direction: A tuple (dx, dy) indicating the movement direction.
        """
        # Update direction
        self._direction = direction
        
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Add new head position
        self._body.appendleft(new_head)
        
        # Remove tail (unless we're growing)
        self._body.pop()
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        """
        # Get the position of the tail
        tail = self._body[-1]
        
        # Add new segment at the tail position (snake won't move yet)
        self._body.append(tail)
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake, preventing 180-degree turns.
        
        Args:
            new_direction: A tuple (dx, dy) indicating the new movement direction.
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
    
    def check_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if a given position collides with any part of the snake's body.
        
        Args:
            position: A tuple (x, y) to check for collision.
            
        Returns:
            bool: True if the position collides with the snake, False otherwise.
        """
        return position in self._body
    
    def check_self_collision(self) -> bool:
        """
        Check if the snake's head collides with any part of its body.
        
        Returns:
            bool: True if the snake collides with itself, False otherwise.
        """
        head = self.head
        # Check if head position exists in the rest of the body
        return head in list(self._body)[1:]
    
    def get_next_head_position(self) -> Tuple[int, int]:
        """
        Calculate the next head position without actually moving.
        
        Returns:
            Tuple[int, int]: The calculated next head position.
        """
        head_x, head_y = self.head
        dx, dy = self._direction
        return (head_x + dx, head_y + dy)