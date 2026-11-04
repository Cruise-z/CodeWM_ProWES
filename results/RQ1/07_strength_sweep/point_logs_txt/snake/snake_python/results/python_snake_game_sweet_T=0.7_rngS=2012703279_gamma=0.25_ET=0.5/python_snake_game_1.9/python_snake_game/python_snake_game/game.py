"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the game lifecycle and manages game state."""
    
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
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode(
            (grid_width * 20, grid_height * 20)
        )
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
            
            # Handle keyboard input for snake movement
            keys = pygame.key.get_pressed()
            direction = self._get_direction(keys)
            if direction:
                self._snake.move(direction)
                
                # Check for collisions
                snake_collided, boundary_collided = self._collision.check_collision(
                    self._snake, self._food
                )
                
                # Handle food eating
                if self._food.check_eaten(self._snake.head):
                    self._snake.grow()
                    self._food.generate_food()
                    self._score += 1
                
                # Check if game over
                if snake_collided or boundary_collided:
                    self._game_over = True
            
            # Draw everything
            self._draw_game()
            self._clock.tick(10)  # Control game speed
        
        # Clean up
        pygame.quit()
        
        if self._game_over:
            return f"Game over! Final score: {self._score}"
        else:
            return "Game completed successfully"
    
    def _get_direction(self, keys: pygame.key.ScancodeWrapper) -> Optional[Tuple[int, int]]:
        """
        Determine snake movement direction based on keyboard input.
        
        Args:
            keys: Pygame key states.
            
        Returns:
            Tuple (dx, dy) representing movement direction or None if no valid input.
        """
        if keys[pygame.K_UP]:
            return (0, -1)
        elif keys[pygame.K_DOWN]:
            return (0, 1)
        elif keys[pygame.K_LEFT]:
            return (-1, 0)
        elif keys[pygame.K_RIGHT]:
            return (1, 0)
        else:
            return None
    
    def _draw_game(self) -> None:
        """
        Draw the current game state on the screen.
        """
        # Fill the screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),
                pygame.Rect(segment[0] * 20, segment[1] * 20, 20, 20)
            )
        
        # Draw food
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),
            pygame.Rect(
                self._food.position[0] * 20,
                self._food.position[1] * 20,
                20,
                20
            )
        )
        
        # Update display
        pygame.display.flip()