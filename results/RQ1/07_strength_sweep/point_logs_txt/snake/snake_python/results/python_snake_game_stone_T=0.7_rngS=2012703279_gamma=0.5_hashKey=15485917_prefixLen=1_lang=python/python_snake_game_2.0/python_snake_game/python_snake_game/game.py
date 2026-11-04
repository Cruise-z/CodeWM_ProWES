"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

from typing import Tuple, List
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(self, screen_width: int = 800, 
                 screen_height: int = 600, 
                 cell_size: int = 20) -> None:
        """
        Initialize the Game with screen dimensions and cell size.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            cell_size: Size of each grid cell in pixels
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._cell_size = cell_size
        
        # Initialize pygame display
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Game state
        self._snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2)
        )
        self._food = Food(screen_width, screen_height, cell_size)
        self._score = 0
        self._game_over = False
        self._clock = pygame.time.Clock()
        
        # Game speed (frames per second)
        self._fps = 10
    
    def _handle_events(self) -> None:
        """
        Handle pygame events including keyboard input for direction changes.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self._snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction((1, 0))
    
    def _update(self) -> None:
        """
        Update game state including snake movement and collision checking.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        head = self._snake.head
        segments = self._snake.segments
        
        # Check wall collision
        if Collision.check_wall_collision(
            head, self._screen_width, self._screen_height, self._cell_size
        ):
            self._game_over = True
            return
            
        # Check self collision
        if Collision.check_self_collision(head, segments):
            self._game_over = True
            return
            
        # Check food collision
        if Collision.check_food_collision(head, self._food.position):
            # Grow snake and increase score
            self._snake.grow()
            self._score += 10
            
            # Generate new food
            self._food.generate_food(segments)
    
    def _draw(self) -> None:
        """
        Draw all game elements on the screen.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._cell_size, self._cell_size)
            )
        
        # Draw food
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(
                self._food.position[0], 
                self._food.position[1], 
                self._cell_size, 
                self._cell_size
            )
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            Status message indicating game outcome
        """
        running = True
        
        while running and not self._game_over:
            self._handle_events()
            self._update()
            self._draw()
            self._clock.tick(self._fps)
            
            # Check for quit event
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
        
        # Display game over message
        if self._game_over:
            font = pygame.font.Font(None, 72)
            game_over_text = font.render("Game Over!", True, (255, 255, 255))
            score_text = font.render(f"Final Score: {self._score}", True, (255, 255, 255))
            
            # Center text on screen
            game_over_rect = game_over_text.get_rect(center=(self._screen_width//2, self._screen_height//2 - 30))
            score_rect = score_text.get_rect(center=(self._screen_width//2, self._screen_height//2 + 30))
            
            self._screen.blit(game_over_text, game_over_rect)
            self._screen.blit(score_text, score_rect)
            pygame.display.flip()
            
            # Wait a bit before quitting
            pygame.time.wait(2000)
        
        return "Game ended successfully"