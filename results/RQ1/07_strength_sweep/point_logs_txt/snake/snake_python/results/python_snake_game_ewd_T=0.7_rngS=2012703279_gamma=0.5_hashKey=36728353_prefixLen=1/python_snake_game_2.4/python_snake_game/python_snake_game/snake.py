"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """Represents the snake in the game."""
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Initialize the snake with a starting position.
        
        Args:
            initial_position: The initial position of the snake's head
        """
        self._body: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (10, 0)  # Moving right by default
        self._growth_pending: int = 0
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the snake's body positions based on its current direction.
        """
        if not self._body:
            return
            
        # Calculate new head position
        head_x, head_y = self._body[0]
        new_head = (head_x + self._direction[0], head_y + self._direction[1])
        
        # Add new head position
        self._body.insert(0, new_head)
        
        # Remove tail if no growth is pending
        if self._growth_pending > 0:
            self._growth_pending -= 1
        else:
            self._body.pop()
            
    def grow(self) -> None:
        """
        Grow the snake by one unit.
        
        The snake will grow when it eats food. The growth occurs
        over the next few moves.
        """
        self._growth_pending += 1
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: The new direction as (x, y) tuple
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
            
    def get_body(self) -> List[Tuple[int, int]]:
        """
        Get the current body positions of the snake.
        
        Returns:
            List of (x, y) tuples representing the snake's body positions
        """
        return self._body.copy()
        
    def get_head(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            Tuple (x, y) representing the snake's head position
        """
        if not self._body:
            return (0, 0)
        return self._body[0]
        
    def get_direction(self) -> Tuple[int, int]:
        """
        Get the current direction of the snake.
        
        Returns:
            Tuple (x, y) representing the snake's current direction
        """
        return self._direction
        
    def set_direction(self, direction: Tuple[int, int]) -> None:
        """
        Set the current direction of the snake.
        
        Args:
            direction: The new direction as (x, y) tuple
        """
        self._direction = direction
        
    def reset(self, position: Tuple[int, int] = (100, 100)) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            position: The new starting position for the snake
        """
        self._body = [position]
        self._direction = (10, 0)
        self._growth_pending = 0