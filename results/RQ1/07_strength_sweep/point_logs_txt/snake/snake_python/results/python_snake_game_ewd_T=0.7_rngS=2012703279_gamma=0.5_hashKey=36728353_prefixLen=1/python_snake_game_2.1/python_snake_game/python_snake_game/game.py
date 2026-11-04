"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, integrates all game components,
and manages the overall game state and flow.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the main game logic and flow.
    
    This class manages the game state, updates game components,
    and controls the main game loop.
    """

    def __init__(self, screen_size: Tuple[int, int] = (800, 600),
                 grid_size: Tuple[int, int] = (40, 30),
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_size: The dimensions of the game window (width, height)
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The size of each snake segment in pixels
        """
        self._screen_width, self._screen_height = screen_size
        self._grid_width, self._grid_height = grid_size
        self._segment_size = segment_size
        
        # Initialize game components
        self._snake = Snake(
            initial_position=(self._grid_width // 2 * segment_size,
                              self._grid_height // 2 * segment_size),
            segment_size=segment_size
        )
        self._food = Food(grid_size=grid_size, segment_size=segment_size)
        self._score = 0
        self._game_over = False
        
        # Initialize pygame display
        pygame.display.set_mode(screen_size)
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution flow, handling events,
        updating game state, and rendering the game.
        """
        clock = pygame.time.Clock()
        running = True
        
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
                    
            # Update game state
            if not self._game_over:
                self._update()
                
            # Render the game
            self._render()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
            
        pygame.quit()
        
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for controlling the snake.
        
        Args:
            key: The pressed key code
        """
        if key == pygame.K_UP:
            self._snake.change_direction((0, -1))
        elif key == pygame.K_DOWN:
            self._snake.change_direction((0, 1))
        elif key == pygame.K_LEFT:
            self._snake.change_direction((-1, 0))
        elif key == pygame.K_RIGHT:
            self._snake.change_direction((1, 0))
            
    def _update(self) -> None:
        """
        Update the game state.
        
        This method moves the snake, checks for collisions, and handles
        food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Get current positions
        snake_segments = self._snake.get_segments()
        food_position = self._food.get_position()
        
        # Check for food collision
        if Collision.check_collision(snake_segments, food_position, self._segment_size):
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
            
        # Check for wall collision
        head_position = self._snake.get_head_position()
        if Collision.check_wall_collision(
            head_position,
            (self._grid_width, self._grid_height),
            self._segment_size
        ):
            self._game_over = True
            
        # Check for self collision
        if Collision.check_self_collision(snake_segments):
            self._game_over = True
            
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black background
        pygame.display.get_surface().fill((0, 0, 0))
        
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            pygame.display.get_surface(),
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self._segment_size, self._segment_size)
        )
        
        # Draw snake
        for segment in self._snake.get_segments():
            pygame.draw.rect(
                pygame.display.get_surface(),
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
            
        # Update display
        pygame.display.flip()
        
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score as an integer
        """
        return self._score
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over