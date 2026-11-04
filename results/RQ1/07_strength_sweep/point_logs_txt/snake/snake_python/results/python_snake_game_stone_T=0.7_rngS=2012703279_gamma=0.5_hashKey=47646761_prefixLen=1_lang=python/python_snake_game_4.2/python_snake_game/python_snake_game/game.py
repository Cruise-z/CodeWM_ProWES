"""
Game orchestration module for the Python Snake Game.

This module manages the overall game lifecycle, including initializing game components,
handling game events, updating game state, and determining game outcomes.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the snake game mechanics and lifecycle.
    
    This class manages the game state, coordinates between different game components,
    and handles the main game loop logic.
    """

    def __init__(self, board_width: int = 800, board_height: int = 600):
        """
        Initialize the game with specified board dimensions.
        
        Args:
            board_width: The width of the game board in pixels
            board_height: The height of the game board in pixels
        """
        self._board_width = board_width
        self._board_height = board_height
        self._snake = Snake()
        self._food = Food(board_width, board_height)
        self._collision = Collision(board_width, board_height)
        self._game_over = False
        self._score = 0

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Initializes pygame, handles events, updates game state, and manages
        game flow until the game ends.
        
        Returns:
            A string describing the final game outcome
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((self._board_width, self._board_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for consistent frame rate
        clock = pygame.time.Clock()
        
        # Game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle arrow key presses to change snake direction
                    if event.key == pygame.K_UP:
                        self._snake.change_direction("UP")
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction("DOWN")
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction("LEFT")
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction("RIGHT")
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game(screen)
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
        # Return game result
        if self._game_over:
            return f"Game Over! Final Score: {self._score}"
        else:
            return "Game exited normally"

    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Get current head position
        head_position = self._snake.head
        
        # Check for collisions
        if (self._collision.check_boundary_collision(head_position) or
            self._collision.check_self_collision(head_position, self._snake.segments)):
            self._game_over = True
            return
        
        # Check if snake ate food
        if self._collision.check_food_collision(head_position, self._food.position):
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Regenerate food
            self._food.regenerate(self._snake.segments)

    def _draw_game(self, screen: pygame.Surface) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: The pygame surface to draw on
        """
        # Fill the screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                screen, 
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], 10, 10)
            )
        
        # Draw food
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            pygame.Rect(self._food.position[0], self._food.position[1], 10, 10)
        )
        
        # Update display
        pygame.display.flip()