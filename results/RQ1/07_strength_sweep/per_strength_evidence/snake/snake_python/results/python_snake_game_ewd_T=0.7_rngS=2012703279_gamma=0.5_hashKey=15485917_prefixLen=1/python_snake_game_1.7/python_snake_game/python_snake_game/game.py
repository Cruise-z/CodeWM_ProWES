"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection systems.
"""

from typing import Tuple, List
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game.
    
    This class manages the game loop, handles user input,
    updates game state, and renders the game screen.
    """

    def __init__(self, window_width: int = 800, window_height: int = 600, 
                 grid_width: int = 40, grid_height: int = 30) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            window_width: Width of the game window in pixels
            window_height: Height of the game window in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
        """
        self._window_width = window_width
        self._window_height = window_height
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = 20
        
        # Initialize game components
        self._snake = Snake(
            initial_position=(self._grid_width // 2 * self._segment_size, 
                             self._grid_height // 2 * self._segment_size),
            segment_size=self._segment_size
        )
        self._food = Food(
            grid_width=grid_width,
            grid_height=grid_height,
            segment_size=self._segment_size
        )
        self._collision = Collision(
            grid_width=grid_width,
            grid_height=grid_height,
            segment_size=self._segment_size
        )
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Initialize pygame display
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode((window_width, window_height))
        self._clock = pygame.time.Clock()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the game flow including event handling, updating game state,
        and rendering the display.
        
        Returns:
            String indicating the outcome of the game ("game_over" or "quit")
        """
        # Initial food generation
        self._food.generate_food(self._snake.get_segments())
        
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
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
                # Move the snake
                self._snake.move()
                
                # Check for collisions
                snake_segments = self._snake.get_segments()
                food_position = self._food.get_position()
                
                # Check if snake ate food
                if self._collision.check_collision(snake_segments, food_position):
                    self._snake.grow()
                    self._food.generate_food(snake_segments)
                    self._score += 10
                    
                # Check boundary collision
                if self._collision.check_boundary_collision(self._snake.get_head_position()):
                    self._game_over = True
                    
                # Check self collision
                if self._collision.check_self_collision(snake_segments):
                    self._game_over = True
                    
            # Render everything
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
        return "game_over" if self._game_over else "quit"
        
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score on the game window.
        """
        # Fill the screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_segments():
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
            
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self._segment_size, self._segment_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._window_width//2, self._window_height//2))
            self._screen.blit(game_over_text, text_rect)
            
        # Update the display
        pygame.display.flip()
        
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score as integer
        """
        return self._score
        
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset(
            (self._grid_width // 2 * self._segment_size, 
             self._grid_height // 2 * self._segment_size)
        )
        self._food.generate_food(self._snake.get_segments())
        self._game_over = False
        self._score = 0