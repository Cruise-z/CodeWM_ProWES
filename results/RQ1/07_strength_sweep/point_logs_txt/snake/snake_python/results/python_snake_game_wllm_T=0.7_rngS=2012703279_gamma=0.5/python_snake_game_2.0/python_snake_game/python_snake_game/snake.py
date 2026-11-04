"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the game.
    
    The snake is composed of multiple segments and moves in a grid-based
    environment. It can grow when it eats food and moves according to
    player input.
    """
    
    def __init__(self, initial_position: List[Tuple[int, int]], 
                 initial_direction: Tuple[int, int] = (1, 0)):
        """
        Initialize the snake with an initial position and direction.
        
        Args:
            initial_position: List of (x, y) tuples representing snake segments.
            initial_direction: Tuple (dx, dy) representing movement direction.
        """
        self._segments = initial_position.copy()
        self._direction = initial_direction
        self._growth_pending = 0
        
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get the current segments of the snake.
        
        Returns:
            List of (x, y) coordinates representing each segment.
        """
        return self._segments.copy()
    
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
        
        Updates the snake's segments by removing the tail and adding a new
        head at the new position based on the current direction.
        """
        if not self._segments:
            return
            
        # Calculate new head position
        head_x, head_y = self._segments[0]
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Add new head
        self._segments.insert(0, new_head)
        
        # Remove tail if no growth is pending
        if self._growth_pending > 0:
            self._growth_pending -= 1
        else:
            self._segments.pop()
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: Tuple (dx, dy) representing the new movement direction.
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
    
    def grow(self) -> None:
        """
        Grow the snake by one segment.
        
        The snake will not actually add a new segment until the next move.
        """
        self._growth_pending += 1
    
    def check_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if a given position collides with any part of the snake.
        
        Args:
            position: Tuple (x, y) to check for collision.
            
        Returns:
            True if the position collides with the snake, False otherwise.
        """
        return position in self._segments
    
    def check_self_collision(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise.
        """
        return self.check_collision(self.head)
    
    def reset(self, initial_position: List[Tuple[int, int]], 
              initial_direction: Tuple[int, int] = (1, 0)) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: List of (x, y) tuples representing snake segments.
            initial_direction: Tuple (dx, dy) representing movement direction.
        """
        self._segments = initial_position.copy()
        self._direction = initial_direction
        self._growth_pending = 0