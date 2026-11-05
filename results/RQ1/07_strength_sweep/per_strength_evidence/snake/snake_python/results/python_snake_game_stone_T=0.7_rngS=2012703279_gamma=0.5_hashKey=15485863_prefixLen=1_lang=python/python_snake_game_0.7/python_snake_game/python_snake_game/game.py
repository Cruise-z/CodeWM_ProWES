"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

from typing import List, Tuple
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game.
    
    This class manages the game state, handles user input,
    updates game objects, and renders the game screen.
    """
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 grid_width: int = 40,
                 grid_height: int = 30,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with specified dimensions and settings.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        # Game configuration
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
        
        # Initialize Pygame display
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Game objects
        self._snake = Snake(
            initial_position=[(100, 100), (80, 100), (60, 100)],
            segment_size=segment_size
        )
        self._food = Food(
            grid_width=grid_width,
            grid_height=grid_height,
            segment_size=segment_size
        )
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Clock for controlling game speed
        self._clock = pygame.time.Clock()
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game loop, user input processing,
        game state updates, and rendering.
        """
        running = True
        
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle keyboard input for snake direction
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
            
            # Update game state
            if not self._game_over:
                self._update_game_state()
            
            # Render everything
            self._render_game()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision detection,
        and food generation.
        """
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if Collision.check_food_collision(
            self._snake.head, 
            self._food.rect
        ):
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 10
        
        # Check for boundary collision
        if Collision.check_boundary_collision(
            self._snake.head,
            self._screen_width,
            self._screen_height
        ):
            self._game_over = True
        
        # Check for self collision
        if Collision.check_self_collision(self._snake.segments):
            self._game_over = True
    
    def _render_game(self) -> None:
        """
        Render the current game state to the screen.
        
        This method clears the screen, draws the snake and food,
        and updates the display.
        """
        # Fill the screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment_rect in self._snake.get_body_rects():
            pygame.draw.rect(self._screen, (0, 255, 0), segment_rect)
        
        # Draw the food
        pygame.draw.rect(self._screen, (255, 0, 0), self._food.rect)
        
        # Update the display
        pygame.display.flip()