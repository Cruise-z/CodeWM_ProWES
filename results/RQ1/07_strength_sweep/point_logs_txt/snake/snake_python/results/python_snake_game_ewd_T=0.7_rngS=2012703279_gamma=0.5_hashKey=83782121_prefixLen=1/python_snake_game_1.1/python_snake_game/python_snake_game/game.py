"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Main game class that orchestrates the game lifecycle."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20, initial_speed: int = 10) -> None:
        """
        Initialize the Game with its parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment in pixels
            initial_speed: Initial game speed (frames per second)
        """
        # Game settings
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size
        self._initial_speed = initial_speed
        
        # Game objects
        self._snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            initial_direction=(1, 0),
            segment_size=segment_size
        )
        self._food = Food(segment_size=segment_size, 
                         screen_width=screen_width, 
                         screen_height=screen_height)
        self._collision = Collision(segment_size=segment_size)
        
        # Game state
        self._score = 0
        self._game_over = False
        self._speed = initial_speed
        
        # Pygame setup
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        self._clock = pygame.time.Clock()
        
    def _handle_events(self) -> None:
        """
        Handle Pygame events including keyboard input for direction changes.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP and self._snake.direction != (0, 1):
                    self._snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN and self._snake.direction != (0, -1):
                    self._snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT and self._snake.direction != (1, 0):
                    self._snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT and self._snake.direction != (-1, 0):
                    self._snake.change_direction((1, 0))
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checking.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check if snake ate the food
        if self._collision.check_collision(self._snake.segments, self._food.position):
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
            # Increase speed slightly with each food eaten
            self._speed = min(self._initial_speed + self._score // 3, 20)
        
        # Check for self collision
        if self._collision.check_self_collision(self._snake.segments):
            self._game_over = True
    
    def _draw_game(self) -> None:
        """
        Draw all game elements to the screen.
        """
        # Fill the screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
        
        # Draw the food
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(self._food.position[0], self._food.position[1], 
                       self._segment_size, self._segment_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._screen_width//2, self._screen_height//2))
            self._screen.blit(game_over_text, text_rect)
        
        # Update the display
        pygame.display.flip()
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the outcome of the game ('quit' or 'game_over')
        """
        running = True
        while running and not self._game_over:
            self._handle_events()
            self._update_game_state()
            self._draw_game()
            self._clock.tick(self._speed)
            
            # Check if window was closed
            if pygame.display.get_active() == 0:
                running = False
                
        # Clean up
        pygame.display.quit()
        pygame.quit()
        
        if self._game_over:
            return "game_over"
        else:
            return "quit"