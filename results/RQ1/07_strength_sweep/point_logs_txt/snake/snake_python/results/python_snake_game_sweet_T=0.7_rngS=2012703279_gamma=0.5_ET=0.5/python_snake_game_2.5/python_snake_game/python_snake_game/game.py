"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, manages game state,
and coordinates between the snake, food, and collision detection.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game loop and game state management."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with default grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        self._game_over = False
        self._score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Game completion status message.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        cell_size = 20
        screen_width = self._grid_width * cell_size
        screen_height = self._grid_height * cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for consistent frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle keyboard input for direction changes
                    if event.key == pygame.K_UP:
                        self._change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._change_direction((1, 0))
            
            # Move the snake
            self._snake.move(self._snake.get_direction())
            
            # Check for collisions
            if self._collision.check_game_over(self._snake):
                self._game_over = True
                break
            
            # Check if snake ate food
            if self._collision.check_collision(self._snake, self._food):
                # Grow the snake
                self._snake.grow()
                # Increase score
                self._score += 10
                # Generate new food
                self._food.respawn()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw snake
            for segment in self._snake.segments:
                pygame.draw.rect(
                    screen,
                    (0, 255, 0),  # Green color
                    pygame.Rect(
                        segment[0] * cell_size,
                        segment[1] * cell_size,
                        cell_size,
                        cell_size
                    )
                )
            
            # Draw food
            pygame.draw.rect(
                screen,
                (255, 0, 0),  # Red color
                pygame.Rect(
                    self._food.position[0] * cell_size,
                    self._food.position[1] * cell_size,
                    cell_size,
                    cell_size
                )
            )
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up pygame
        pygame.quit()
        
        if self._game_over:
            return f"Game over! Final score: {self._score}"
        else:
            return "Game completed successfully"
    
    def _change_direction(self, direction: Tuple[int, int]) -> None:
        """
        Change the snake's direction if it's not a 180-degree turn.
        
        Args:
            direction: Tuple (dx, dy) indicating desired movement direction.
        """
        self._snake.set_direction(direction)
    
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: Current score.
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if game is over, False otherwise.
        """
        return self._game_over