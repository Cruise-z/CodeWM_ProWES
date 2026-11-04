"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the game lifecycle,
including event handling, rendering, and game state updates.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game.
    
    This class handles the game loop, event processing, rendering,
    and game state management.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 cell_size: int = 20) -> None:
        """
        Initialize the game with specified dimensions.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            cell_size: Size of each grid cell in pixels
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._cell_size = cell_size
        
        # Initialize Pygame display
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(screen_width, screen_height, cell_size)
        self._clock = pygame.time.Clock()
        
        # Game state
        self._running = True
        self._score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("quit" or "game_over")
        """
        while self._running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
        
        return "quit" if not self._running else "game_over"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for controlling the snake.
        
        Args:
            key: The pressed key code
        """
        # Define direction mappings
        direction_map = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction if valid key pressed
        if key in direction_map:
            self._snake.change_direction(direction_map[key])
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (Collision.check_collision_with_walls(self._snake, self._screen_width, 
                                                self._screen_height, self._cell_size) or
            Collision.check_collision_with_self(self._snake)):
            self._running = False
            return
        
        # Check if snake ate food
        if Collision.check_collision_with_food(self._snake, self._food):
            self._snake.grow()
            self._food.respawn()
            self._score += 1
    
    def _render(self) -> None:
        """
        Render the game state to the screen.
        """
        # Fill screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw food
        self._food.draw(self._screen)
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._cell_size, self._cell_size)
            )
        
        # Update display
        pygame.display.flip()
    
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score
        """
        return self._score